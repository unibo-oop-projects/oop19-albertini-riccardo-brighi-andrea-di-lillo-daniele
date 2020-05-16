package controller.viewgameController;

import controller.FinalPageController;
import controller.HelpController;
import controller.PauseController;
import controller.mainController.MainController;
import controller.mainController.MainControllerImpl;
import controller.mouseActions.MouseMovement;
import element.Point2D;
import element.Point2DImpl;
import javafx.animation.Interpolator;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Shape;
import javafx.fxml.FXML;

import java.io.IOException;
import java.util.List;

import javafx.scene.control.Label;
import javafx.animation.*;
import javafx.scene.layout.*;
import javafx.util.*;

import java.util.*;
import java.util.stream.Collectors;

import model.block.BlockView;
import model.bonusBlock.BonusBlock;
import model.bonusBlock.BonusFactory;
import model.bonusBlock.BonusFactoryImpl;
import model.bonusBlock.BonusType;
import utility.Observer;
import utility.Source;
import view.ball.BallView;
import view.ball.BallViewFactoryImpl;
import view.bonus.BonusView;
import view.bonus.BonusViewFactoryImpl;
import view.bonus.BonusViewImpl;

/**
 * The Controller related to the gamePage.fxml GUI.
 */
public final class ViewGameControllerImpl implements ViewGameController {

    @FXML
    private Pane MainPane;

    @FXML
    private BorderPane GameBorderPane;

    @FXML
    private BorderPane BlockPane;

    @FXML
    private Label lblPoint;

    @FXML
    private Label lblTopScore;

    @FXML
    public Button btnEasterEggRight;

    @FXML
    public Button btnEasterEggTop;

    @FXML
    public Button btnEasterEggLeft;

    @FXML
    public Button btnEasterEggBottom;

    /*Pause Controller*/
    private PauseController pauseController;

    /*Help Controller*/
    private HelpController helpController;

    /*Main Controller*/
    private MainController mainController;

    private int playerBestScore = 0;

    private final int maxBlockOnLine = 7;

    private final double BlockPaneWidth = 350;

    private final int differenceBonusNormal = 25;

    private final double headerY = 120;

    private final int lastRow = 7;

    private int easterEgg = 0;

    private BonusFactory bonus;

    private List<Shape> myBlock = new ArrayList<>();

    public void initialize() throws IOException {

        this.BlockPane.setPrefWidth(this.BlockPaneWidth);
        double blockPaneHeight = 600;
        this.BlockPane.setPrefHeight(blockPaneHeight);

        this.addPausePage();
        this.addHelpPage();

        /* Send main controller to Pause Controller*/
        this.mainController = new MainControllerImpl(this);

        Set<Point2D> firstPosition = new HashSet<>();
        firstPosition.add(this.mainController.getBallsStartPosition().isPresent() ? this.mainController.getBallsStartPosition().get() : null);
        this.drawBalls(firstPosition);

        this.playerBestScore = this.mainController.getPlayerBestScore();
        this.lblTopScore.setText(Integer.toString(this.playerBestScore));

        Map<BonusFactoryImpl.bonusType, Observer<BonusBlock>> bonusMap = new HashMap<BonusFactoryImpl.bonusType, Observer<BonusBlock>>(){
            {
                put(BonusFactoryImpl.bonusType.ADDBALL, new Observer<BonusBlock>() {
                    @Override
                    public void update(Source<? extends BonusBlock> source, BonusBlock argument) {
                        addBall();
                    }
                });

                put(BonusFactoryImpl.bonusType.COIN, new Observer<BonusBlock>() {
                    @Override
                    public void update(Source<? extends BonusBlock> source, BonusBlock argument) { addCoin(); }
                });

                put(BonusFactoryImpl.bonusType.HORIZONTAL, new Observer<BonusBlock>() {
                    @Override
                    public void update(Source<? extends BonusBlock> source, BonusBlock argument) {
                        rowHit(argument.getPosition().getY());
                    }
                });

                put(BonusFactoryImpl.bonusType.VERTICAL, new Observer<BonusBlock>() {
                    @Override
                    public void update(Source<? extends BonusBlock> source, BonusBlock argument) {
                        columnHit(argument.getPosition().getX());
                    }
                });
            }
        };

        bonus = new BonusFactoryImpl(bonusMap);

        this.createMap();
        this.setMap();

        new MouseMovement(this.GameBorderPane, this.mainController);
    }

    private Point2D getPosition(Shape shape) {
        if (shape instanceof BlockView) {
            return new Point2DImpl(((BlockView) shape).getX(), ((BlockView) shape).getY());
        }
        else {
            return new Point2DImpl(((BonusView) shape).getPosition().getX(), ((BonusView) shape).getPosition().getY());
        }
    }

    private void addPausePage() throws IOException {
        /* Aggiungiamo pagina Pause */
        FXMLLoader loaderPause = new FXMLLoader(getClass().getResource("./../../layouts/pause.fxml"));
        Pane panePause = (Pane) loaderPause.load();
        this.pauseController = loaderPause.<PauseController>getController();
        this.pauseController.init(() -> this.mainController.restartGame());
        this.MainPane.getChildren().add(panePause);
    }

    private void addHelpPage() throws IOException {
        /* Aggiungiamo pagina Help */
        FXMLLoader loaderHelp = new FXMLLoader(getClass().getResource("./../../layouts/helpPage.fxml"));
        Pane paneHelp = (Pane) loaderHelp.load();
        this.helpController = loaderHelp.<HelpController>getController();
        this.helpController.init(false, () -> this.mainController.restartGame());
        this.MainPane.getChildren().add(paneHelp);
    }

    private void addLosePage() throws IOException {
        FXMLLoader loaderEndGame = new FXMLLoader(getClass().getResource("./../../layouts/endGamePage.fxml"));
        Parent root = loaderEndGame.load();
        //Set Y of second scene to Height of window
        root.translateYProperty().set(this.MainPane.getScene().getHeight());
        //Add second scene. Now both first and second scene is present
        this.MainPane.getChildren().add(root);

        /*FinalPage Controller*/
        FinalPageController finalPageController = loaderEndGame.<FinalPageController>getController();
        finalPageController.setPlayerScore(Integer.parseInt(this.lblPoint.getText()));

        //Create new TimeLine animation
        Timeline timeline = new Timeline();
        //Animate Y property
        KeyValue kv = new KeyValue(root.translateYProperty(), 0, Interpolator.EASE_IN);
        KeyFrame kf = new KeyFrame(Duration.seconds(1.8), kv);
        timeline.getKeyFrames().add(kf);
        timeline.play();
    }

    public int getMaxBlockOnLine() {
        return maxBlockOnLine;
    }

    public double getBlockPaneWidth() {
        return this.BlockPaneWidth;
    }

    public List<Shape> getMyBlock() {
        return this.myBlock;
    }

    /*graph*/
    public void drawBalls(final Set<Point2D> point2DSet) {
        Platform.runLater(() -> {
            this.BlockPane.getChildren().removeIf(i -> i instanceof BallView);
            this.BlockPane.getChildren()
                    .addAll(point2DSet.stream()
                            .map(i -> new BallViewFactoryImpl().standardBalls(i, this.mainController.getRadius(), this.mainController.getColor()))
                            .collect(Collectors.toSet()));
        });
    }

    private boolean setNormalBlock() {
        return new Random().nextInt(100) % 3 == 0;
    }

    private boolean setBonusBlock() {
        return new Random().nextInt(100) % 10 == 0;
    }

    private Shape newNormalBlock (double x, double y, int amount) {
        return new BlockView(x, y, amount);
    }

    private Shape newBonusBlock(double x, double y) {
        return new BonusViewFactoryImpl().bonusBlock(
                new Point2DImpl(x, y),
                10,
                "",
                bonus.random(new Point2DImpl(x, y))
        );
    }

    private void createMap() {
        for (int x = 0; x < this.maxBlockOnLine * 50 || this.myBlock.isEmpty(); x += 50) {
            if (this.setBonusBlock()) {
                this.myBlock.add(this.newBonusBlock(x + this.differenceBonusNormal, 50 + this.headerY + this.differenceBonusNormal));
            }else if (this.setNormalBlock()) {
                Shape block = this.newNormalBlock(x, 50 + this.headerY, 1);
                this.myBlock.add(block);
            }
        }
    }

    /*graph*/
    private void setMap() {
        this.deleteAllBlocks();
        for (Shape block : this.myBlock) {
            this.BlockPane.getChildren().add(block);
            if (block instanceof BlockView) this.BlockPane.getChildren().add(((BlockView) block).getText());
        }
    }

    /*graph*/
    private void deleteAllBlocks() {
        for (Shape block : this.myBlock) {
            this.BlockPane.getChildren().remove(block);
            if (block instanceof BlockView) this.BlockPane.getChildren().remove(((BlockView) block).getText());
        }
    }

    /*graph*/
    private void updateBestScore() {
        this.lblTopScore.setText(this.lblPoint.getText());
        this.playerBestScore = Integer.parseInt(this.lblPoint.getText());
    }

    private List<Shape> newBlockLine() {
        List<Shape> tmpLine = new ArrayList<>();
        for (int x = 0; x < this.maxBlockOnLine * 50 || tmpLine.isEmpty(); x += 50) {
            if (setBonusBlock())
                tmpLine.add(this.newBonusBlock(x + this.differenceBonusNormal, 50 + this.headerY + this.differenceBonusNormal));
            else if (this.setNormalBlock())
                tmpLine.add(this.newNormalBlock(x, 50 + this.headerY, Integer.parseInt(this.lblPoint.getText())+1));
        }
        return tmpLine;
    }

    /*graph*/
    private void addNewBlockLine(List<Shape> list) {
        Platform.runLater(() -> {
            for (Shape block : this.myBlock) {
                double y = this.getPosition(block).getY();
                y+= 50;
                if(block instanceof BlockView){
                    BlockView selectedBlock = (BlockView) block;
                    selectedBlock.updateBrightenColor(0.12f);
                    selectedBlock.setY(y);
                    selectedBlock.getText().setY(y + 30);
                }else {
                    BonusView selectedBonus = (BonusView) block;
                    selectedBonus.setPosition(new Point2DImpl(selectedBonus.getPosition().getX(), y));
                }
                list.add(block);
            }

            this.myBlock = list;

            this.setMap();
            this.incrementPointLabel();
            this.removeBonus();

            if (this.checkLose()) {
                this.mainController.gameOver();
                try {
                    this.addLosePage();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else if (Integer.parseInt(this.lblPoint.getText()) > this.playerBestScore) this.updateBestScore();
        });
    }

    /*graph*/
    public void newLine() {
        this.addNewBlockLine(this.newBlockLine());
    }

    private void columnHit(double index) {
        Platform.runLater(() -> {
            this.myBlock.stream()
                    .filter(i -> i instanceof BlockView)
                    .filter(i -> ((BlockView) i).getX() == index-(this.differenceBonusNormal-i.getStrokeWidth()/2))
                    .forEach(i -> this.normalBlockHit(i, 1));
        });
    }

    private void rowHit(double index) {
        Platform.runLater(() -> {
            this.myBlock.stream()
                    .filter(i -> i instanceof BlockView)
                    .filter(i -> ((BlockView) i).getY() == index-(this.differenceBonusNormal-i.getStrokeWidth()/2))
                    .forEach(i -> this.normalBlockHit(i, 1));
        });
    }

    /*graph*/
    public void blockHit (List<Shape> blockList, int amount) {
        for (Shape block : blockList)
            if(block instanceof BlockView)
                this.normalBlockHit(block, amount);
            else this.bonusBlockHit(block);
    }

    /*graph*/
    private void normalBlockHit(Shape block, int amount) {
        Platform.runLater(() -> {
            BlockView blockHitted = (BlockView) block;
            blockHitted.getHit(amount);
            if (blockHitted.deletedBlock()) {
                this.BlockPane.getChildren().remove(blockHitted);
                this.BlockPane.getChildren().remove(blockHitted.getText());
                this.myBlock.remove(block);
            }
        });
    }

    /*graph*/
    private void bonusBlockHit(Shape bonusBlock) {
        Platform.runLater(() -> {
            BonusViewImpl bonusHitted = (BonusViewImpl) bonusBlock;
            BonusType bt = bonusHitted.hit();
            if(bt == BonusFactoryImpl.bonusType.ADDBALL || bt == BonusFactoryImpl.bonusType.COIN){
                this.BlockPane.getChildren().remove(bonusBlock);
                this.myBlock.remove(bonusBlock);
            }
        });
    }

    private void incrementPointLabel() {
        this.lblPoint.setText(
                Integer.toString(Integer.parseInt(this.lblPoint.getText()) + 1));
    }

    /*graph*/
    private void removeBonus() {
        List<Shape> tmpBonus = new ArrayList<>();
        for(Shape bonus : this.myBlock)
            if(bonus instanceof BonusView)
                if(((BonusView) bonus).getPosition().getY() == 395 || ((BonusView) bonus).ishitted()){
                    this.BlockPane.getChildren().remove(bonus);
                    tmpBonus.add(bonus);
                }

        tmpBonus.forEach(i -> this.myBlock.remove(i));
    }

    private boolean checkLose() {
        for (Shape elem : this.myBlock) {
            if (elem instanceof BlockView)
                if (this.getPosition(elem).getY() == ((this.lastRow * 50) + this.headerY + elem.getStrokeWidth()/2) &&
                        !((BlockView) elem).deletedBlock()) {
                    return true;
                }
        }
        return false;
    }

    private void addCoin() {
        this.mainController.incrementMoney();
    }

    private void addBall() {
        this.mainController.addBall();
    }

    public void clickPause() {
        this.mainController.pauseGame();
        this.pauseController.apriPause();
    }

    public void clickHelp() {
        this.mainController.pauseGame();
        this.helpController.openHelp();
    }



    /*EASTER EGG*/

    public void clickRight() {
        this.btnEasterEggRight.setDisable(true);
        this.easterEgg++;
        if (this.easterEgg == 4) {
            this.runEasterEgg();
        }
    }

    public void clickLeft() {
        this.btnEasterEggLeft.setDisable(true);
        this.easterEgg++;
        if (this.easterEgg == 4) {
            this.runEasterEgg();
        }
    }

    public void clickTop() {
        this.btnEasterEggTop.setDisable(true);
        this.easterEgg++;
        if (this.easterEgg == 4) {
            this.runEasterEgg();
        }
    }

    public void clickBottom() {
        this.btnEasterEggBottom.setDisable(true);
        this.easterEgg++;
        if (this.easterEgg == 4) {
            this.runEasterEgg();
        }
    }

    private void runEasterEgg(){
        ImageView img = new ImageView();
        img.setImage(new Image(String.valueOf(ClassLoader.getSystemResource("images/EasterEgg.png"))));
        img.setFitHeight(225);
        img.setFitWidth(400);
        img.setX(-17.5);
        img.setY(100);
        this.GameBorderPane.getChildren().add(img);
        for(int i = 0; i < 100; i++){ this.addBall(); this.incrementPointLabel();}
    }

}