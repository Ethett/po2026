package agh.po.symulatorgui;

import agh.po.symulator.Komponent;
import agh.po.symulator.Samochod;
import agh.po.symulator.SamochodListener;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController implements SamochodListener {

    public ComboBox<Samochod> carComboBox;
    public Button addCarButton;
    public Button removeCarButton;
    public TextField modelTextField;
    public TextField plateTextField;
    public TextField weightTextField;
    public TextField speedTextField;
    public TextField carStateTextField;
    public Button startButton;
    public Button stopButton;
    public TextField gearboxNameTextField;
    public TextField gearboxPriceTextField;
    public TextField gearboxWeightTextField;
    public TextField gearTextField;
    public Button gearUpButton;
    public Button gearDownButton;
    public TextField engineNameTextField;
    public TextField enginePriceTextField;
    public TextField engineWeightTextField;
    public TextField rpmTextField;
    public Button gasUpButton;
    public Button gasDownButton;
    public TextField clutchNameTextField;
    public TextField clutchPriceTextField;
    public TextField clutchWeightTextField;
    public TextField clutchStateTextField;
    public Button clutchPressButton;
    public Button clutchReleaseButton;
    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;

    private final ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod;

    @FXML
    public void initialize() {
        samochody.add(new Samochod(
                "Fiat", "KR 12345", 170,
                new Silnik("Silnik 1.4", 120, 4000, 6000),
                new SkrzyniaBiegow("Skrzynia 5-biegowa", 40, 2000, 0, 5, 1, new Sprzeglo("Sprzęgło standard", 12, 700))
        ));
        samochody.add(new Samochod(
                "Audi", "KR 67890", 240,
                new Silnik("Silnik 3.0 V6", 190, 9500, 7000),
                new SkrzyniaBiegow("Skrzynia 6-biegowa", 55, 4200, 0, 6, 1, new Sprzeglo("Sprzęgło sportowe", 16, 1500))
        ));

        carComboBox.setItems(samochody);
        carComboBox.setOnAction(event ->
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
    }

    private void ustawAktywny(Samochod nowy) {
        if (samochod != null) samochod.removeListener(this);
        samochod = nowy;
        if (samochod != null) samochod.addListener(this);
        refresh();
    }

    @Override
    public void update() {
        refresh();
    }

    private void refresh() {
        if (samochod == null) {
            return;
        }

        modelTextField.setText(samochod.getModel());
        plateTextField.setText(samochod.getNrRejest());
        weightTextField.setText(String.valueOf(samochod.getWaga()));
        speedTextField.setText(String.valueOf(samochod.getPredkosc()));
        carStateTextField.setText(samochod.getSilnik().getObroty() > 0 ? "Włączony" : "Wyłączony");

        pokazKomponent(samochod.getSkrzynia(), gearboxNameTextField, gearboxPriceTextField, gearboxWeightTextField);
        gearTextField.setText(String.valueOf(samochod.getSkrzynia().getAktualnyPrzelozenie()));

        pokazKomponent(samochod.getSilnik(), engineNameTextField, enginePriceTextField, engineWeightTextField);
        rpmTextField.setText(String.valueOf(samochod.getSilnik().getObroty()));

        pokazKomponent(samochod.getSkrzynia().getSprzeglo(), clutchNameTextField, clutchPriceTextField, clutchWeightTextField);
        clutchStateTextField.setText(samochod.getSkrzynia().getSprzeglo().getStanSprzegla() ? "Wciśnięte" : "Zwolnione");

        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());
    }

    private void pokazKomponent(Komponent k, TextField nazwaField, TextField cenaField, TextField wagaField) {
        nazwaField.setText(k.getNazwa());
        cenaField.setText(String.valueOf(k.getCena()));
        wagaField.setText(String.valueOf(k.getWaga()));
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    @FXML
    private void onStartButton() {
        samochod.wlacz();
    }

    @FXML
    private void onStopButton() {
        samochod.wylacz();
    }

    @FXML
    private void ongearUpButton() {
        try {
            samochod.zwiekszBieg();
        } catch (IllegalStateException e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void ongearDownButton() {
        try {
            samochod.zmniejszBieg();
        } catch (IllegalStateException e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void ongasUpButton() {
        samochod.zwiekszObroty(500);
    }

    @FXML
    private void ongasDownButton() {
        samochod.zmniejszObroty(500);
    }

    @FXML
    private void clutchPressButton() {
        samochod.wcisnijSprzeglo();
    }

    @FXML
    private void clutchReleaseButton() {
        samochod.zwolnijSprzeglo();
    }
}

