package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import model.player.Player;
import model.player.PlayersCollection;
import model.player.PlayersCollectionImpl;
import org.json.simple.parser.ParseException;
import utility.BallColor;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ShopController implements Initializable {

    private static final int COSTRADIUS = 5;
    private static final int COSTCOLOR = 2;
    private static final int COSTDMG = 5;

    @FXML
    private Label lblMoney;
    @FXML
    private Pane rootPane;
    @FXML
    private Pane pane;
    @FXML
    private Label lblDmg;
    @FXML
    private Circle circleColor;
    @FXML
    private HBox boxRadius;
    @FXML
    private ChoiceBox<BallColor> boxColor;

    Player p;
    PlayersCollection pC;

    private void updateRadius(Set<Integer> set) {
        IntStream.range(6, 13).
                filter(v -> !set.contains(v)).
                forEach(v -> {
                    BorderPane brdPane = createBrdPane();
                    Label lbl = createLabel(Integer.toString(v));
                    brdPane.setTop(lbl);
                    brdPane.setBottom(createBtn(v));
                    brdPane.setCenter(createCircle(v));
                    BorderPane.setAlignment(lbl, Pos.CENTER);

                    boxRadius.getChildren().add(brdPane);
                });
    }

    private void updateColor() {

        boxColor.getItems().addAll(Stream.of(BallColor.values()).
                filter(c -> !p.getColors().contains(c)).
                collect(Collectors.toSet()));

        boxColor.getSelectionModel().selectFirst();
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        try {

            PlayersCollectionImpl.getLeaderboard().getCurrentPlayer().ifPresentOrElse(
                    player -> {


                        try {
                            pC = PlayersCollectionImpl.getLeaderboard();
                        } catch (IOException | ParseException e) {
                            e.printStackTrace();
                        }
                        p = pC.getCurrentPlayer().get();



                        //p = player;
                        lblMoney.setText(Integer.toString(player.getCurrentMoney()));
                        lblDmg.setText(p.getCurrentBallDamage().toString());

                        updateRadius(player.getUnlockedRadius());
                        updateColor();

                    },
                    () -> {

                        pane.getChildren().clear();
                        Label b = createLabel("PER ACCEDERE ALLO SHOP \n BISOGNA PRIMA EFFETTUARE IL LOGIN");

                        ImageView img = new ImageView();
                        img.setLayoutX(82);
                        img.setLayoutY(105);
                        img.setImage(new Image("@/../images/Login-button.png"));
                        img.setOnMouseClicked(e -> {
                            try {
                                pane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/playerInsertionPage.fxml"));
                                rootPane.getChildren().setAll(pane);
                            } catch (IOException ioException) {
                                ioException.printStackTrace();
                            }
                        });
                        pane.getChildren().addAll(img, b);
                    }
            );
        } catch (IOException |
                ParseException e) {
            e.printStackTrace();

        }
    }

    private Button createBtn(Integer a) {
        Button btn = new Button(a.toString());
        btn.setMaxWidth(300);
        btn.setOnAction(b -> {
            if (buying(COSTRADIUS)) {
                p.addUnlockedRadius(a);
                boxRadius.getChildren().remove(btn.getParent());
            }
        });
        return btn;
    }

    private BorderPane createBrdPane() {
        BorderPane borderPane = new BorderPane();
        borderPane.getStyleClass().add("borderPane_style");
        borderPane.setPadding(new Insets(5, 5, 3, 5));
        return borderPane;
    }

    private Label createLabel(String text) {
        Label lbl = new Label(text);
        lbl.setTextFill(Color.WHITE);
        return lbl;
    }

    private Circle createCircle(int radius) {
        Circle c = new Circle(radius * 2.5);
        c.setFill(Color.WHITE);
        return c;
    }

    private boolean buying(Integer cost) {
        if (p.hasEnoughMoney(cost)) {
            p.useMoney(cost);
            lblMoney.setText(Integer.toString(p.getCurrentMoney()));
            return true;
        }
        return false;
    }

    @FXML
    private void onChangeColor() {
        if (!boxColor.getItems().isEmpty()) {
            Color c = boxColor.getValue().getColor();
            circleColor.setFill(c);

        } else {
            circleColor.setFill(BallColor.WHITE.getColor());
        }
    }

    @FXML
    public void btnBuyColor() {
        if (buying(COSTCOLOR) && !boxColor.getItems().isEmpty()) {
            p.addNewColor(boxColor.getValue());
            boxColor.getItems().remove(boxColor.getValue());
            boxColor.getSelectionModel().selectFirst();
        }
    }

    @FXML
    public void btnBuyDmg() {
        if (buying(COSTDMG)) {
            p.incrementDamage();
            lblDmg.setText(p.getCurrentBallDamage().toString());
        }
    }

    public void backHome() throws IOException, ParseException {
        pC.update();
        Pane mainPane = FXMLLoader.load(ClassLoader.getSystemResource("layouts/main.fxml"));
        rootPane.getChildren().setAll(mainPane);
    }

    private void updatePlayer() throws IOException, ParseException {
        PlayersCollectionImpl.getLeaderboard().update();
    }

}
