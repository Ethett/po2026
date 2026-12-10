package agh.po.symulatorgui;

import agh.po.symulator.Samochod;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;


public class SamochodController {

    public ComboBox carComboBox;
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

    private Samochod samochod;
    public void initialize() {
        samochod = new Samochod();

    }
    @FXML
    private void onStartButton() {
        samochod.wlacz();
        System.out.println("Włączono samochód, obroty: " + samochod.getSilnik().getObroty());
    }

    @FXML
    private void onStopButton() {
        samochod.wylacz();
        System.out.println("Wyłączono samochód, obroty: " + samochod.getSilnik().getObroty());
    }

    @FXML
    private void ongearUpButton() {
        try {
            samochod.zwiekszBieg();
            System.out.println("Zwiększono bieg: " + samochod.getSkrzynia().getAktualnyPrzelozenie());
        } catch (IllegalStateException e) {
            System.out.println("Błąd zmiany biegu: " + e.getMessage());
        }
    }

    @FXML
    private void ongearDownButton() {
        try {
            samochod.zmniejszBieg();
            System.out.println("Zmniejszono bieg: " + samochod.getSkrzynia().getAktualnyPrzelozenie());
        } catch (IllegalStateException e) {
            System.out.println("Błąd zmiany biegu: " + e.getMessage());
        }
    }

    @FXML
    private void ongasUpButton() {
        samochod.zwiekszObroty(500);
        System.out.println("Dodano gazu, obroty: " + samochod.getSilnik().getObroty());
    }

    @FXML
    private void ongasDownButton() {
        samochod.zmniejszObroty(500);
        System.out.println("Ujęto gazu, obroty: " + samochod.getSilnik().getObroty());
    }

    @FXML
    private void clutchPressButton() {
        samochod.wcisnijSprzeglo();
        System.out.println("Wciśnięto sprzęgło: " + samochod.getSkrzynia().getSprzeglo().getStanSprzegla());
    }

    @FXML
    private void clutchReleaseButton() {
        samochod.zwolnijSprzeglo();
        System.out.println("Zwolniono sprzęgło: " + samochod.getSkrzynia().getSprzeglo().getStanSprzegla());
    }








}

