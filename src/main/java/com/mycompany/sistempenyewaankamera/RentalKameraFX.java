package com.mycompany.sistempenyewaankamera;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class RentalKameraFX extends Application {

    private Stage stage;
    private Scene loginScene;
    private Scene dashboardScene;

    private TextField txtUsername;
    private PasswordField txtPassword;

    private TableView<Kamera> tabelKamera;
    private TextField txtCari;
    private ComboBox<String> cmbStatus;
    private Label lblStatus;

    private ObservableList<Kamera> dataTabel =
            FXCollections.observableArrayList();

    @Override
    public void start(Stage primaryStage) {

        stage = primaryStage;

        SistemPenyewaanKamera.siapkanDataUntukGUI();

        loginScene = buatSceneLogin();
        dashboardScene = buatSceneDashboard();

        stage.setTitle("Sistem Penyewaan Kamera");
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.setWidth(1100);
        stage.setHeight(700);

        stage.setScene(loginScene);
        stage.centerOnScreen();
        stage.show();
    }

    private Scene buatSceneLogin() {

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(30));

        VBox panelLogin = new VBox(15);
        panelLogin.setAlignment(Pos.CENTER);
        panelLogin.setMaxWidth(380);

        Label judul = new Label("RENTAL KAMERA");
        judul.setStyle("-fx-font-size: 27px; -fx-font-weight: bold;");

        Label keterangan = new Label("Silakan login untuk masuk ke sistem");

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(15);
        form.setAlignment(Pos.CENTER);

        Label labelUsername = new Label("Username");
        txtUsername = new TextField();
        txtUsername.setPromptText("Masukkan username");

        Label labelPassword = new Label("Password");
        txtPassword = new PasswordField();
        txtPassword.setPromptText("Masukkan password");

        form.add(labelUsername, 0, 0);
        form.add(txtUsername, 1, 0);
        form.add(labelPassword, 0, 1);
        form.add(txtPassword, 1, 1);

        Button btnLogin = new Button("Login");
        btnLogin.setPrefWidth(180);

        Label pesan = new Label();

        btnLogin.setOnAction(event -> {
            String username = txtUsername.getText();
            String password = txtPassword.getText();

            if (username.equals("admin") &&
                password.equals("kamera123")) {

                pesan.setText("");
                perbaruiTabel();
                stage.setScene(dashboardScene);
                stage.centerOnScreen();

            } else {
                pesan.setText("Username atau password salah!");
            }
        });

        txtPassword.setOnAction(event -> btnLogin.fire());

        panelLogin.getChildren().addAll(
                judul,
                keterangan,
                form,
                btnLogin,
                pesan
        );

        root.setCenter(panelLogin);

        return new Scene(root, 1100, 700);
    }

    private Scene buatSceneDashboard() {

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));

        Label judul = new Label("DASHBOARD RENTAL KAMERA");
        judul.setStyle("-fx-font-size: 23px; -fx-font-weight: bold;");

        Button btnLogout = new Button("Logout");

        HBox bagianAtas = new HBox(15);
        bagianAtas.setAlignment(Pos.CENTER_LEFT);
        bagianAtas.getChildren().addAll(judul, btnLogout);

        btnLogout.setOnAction(event -> {
            txtUsername.clear();
            txtPassword.clear();
            stage.setScene(loginScene);
            stage.centerOnScreen();
        });

        VBox menuSamping = new VBox(15);
        menuSamping.setPadding(new Insets(15));
        menuSamping.setPrefWidth(150);

        Label menu = new Label("MENU");
        menu.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        Button btnMuat = new Button("Muat Data");
        Button btnSimpan = new Button("Simpan Data");

        btnMuat.setMaxWidth(Double.MAX_VALUE);
        btnSimpan.setMaxWidth(Double.MAX_VALUE);

        menuSamping.getChildren().addAll(
                menu,
                btnMuat,
                btnSimpan
        );

        Label labelCari = new Label("Cari Kamera:");
        txtCari = new TextField();
        txtCari.setPromptText("Cari kode, merek, atau jenis kamera");

        Label labelFilter = new Label("Status:");
        cmbStatus = new ComboBox<>();
        cmbStatus.getItems().addAll(
                "Semua",
                "Tersedia",
                "Disewa"
        );
        cmbStatus.setValue("Semua");

        HBox bagianPencarian = new HBox(10);
        bagianPencarian.setAlignment(Pos.CENTER_LEFT);
        bagianPencarian.getChildren().addAll(
                labelCari,
                txtCari,
                labelFilter,
                cmbStatus
        );

        tabelKamera = new TableView<>();
        tabelKamera.setItems(dataTabel);
        tabelKamera.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        TableColumn<Kamera, String> kolomKode =
                new TableColumn<>("Kode Kamera");
        kolomKode.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getKode()
                )
        );

        TableColumn<Kamera, String> kolomMerk =
                new TableColumn<>("Merek Kamera");
        kolomMerk.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getMerk()
                )
        );

        TableColumn<Kamera, String> kolomJenis =
                new TableColumn<>("Jenis");
        kolomJenis.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(
                        cell.getValue().getJenis()
                )
        );

        TableColumn<Kamera, String> kolomHarga =
                new TableColumn<>("Harga per Hari");
        kolomHarga.setCellValueFactory(cell ->
                new javafx.beans.property.SimpleStringProperty(
                        String.format(
                                "Rp%,.0f",
                                cell.getValue().hitungBiaya(1)
                        )
                )
        );

        TableColumn<Kamera, String> kolomStatus =
                new TableColumn<>("Status");
        kolomStatus.setCellValueFactory(cell -> {
            String status = cell.getValue().isTersedia()
                    ? "Tersedia" : "Disewa";

            return new javafx.beans.property.SimpleStringProperty(status);
        });

        tabelKamera.getColumns().addAll(
                kolomKode,
                kolomMerk,
                kolomJenis,
                kolomHarga,
                kolomStatus
        );

        lblStatus = new Label("Data kamera siap ditampilkan.");

        VBox bagianTengah = new VBox(15);
        bagianTengah.setPadding(new Insets(15));
        bagianTengah.getChildren().addAll(
                bagianPencarian,
                tabelKamera,
                lblStatus
        );

        btnMuat.setOnAction(event -> {
            boolean berhasil = muatDataGUI();
            perbaruiTabel();

            if (berhasil) {
                lblStatus.setText("Data berhasil dimuat.");
            } else {
                lblStatus.setText("Data gagal dimuat atau file belum tersedia.");
            }
        });

        btnSimpan.setOnAction(event -> {
            SistemPenyewaanKamera.simpanDataObjek();
            lblStatus.setText("Perintah penyimpanan data telah dijalankan.");
        });

        txtCari.setOnKeyReleased((KeyEvent event) -> filterKamera());

        cmbStatus.setOnAction(event -> filterKamera());

        tabelKamera.setOnMouseClicked((MouseEvent event) -> {
            if (event.getClickCount() == 2) {
                Kamera kamera = tabelKamera.getSelectionModel()
                        .getSelectedItem();

                if (kamera != null) {
                    lblStatus.setText(
                            "Kamera dipilih: " + kamera.getMerk()
                            + " (" + kamera.getKode() + ")"
                    );
                }
            }
        });

        btnSimpan.setOnMouseEntered(event ->
                btnSimpan.setStyle("-fx-background-color: lightblue;")
        );

        btnSimpan.setOnMouseExited(event ->
                btnSimpan.setStyle("")
        );

        root.setTop(bagianAtas);
        root.setLeft(menuSamping);
        root.setCenter(bagianTengah);

        perbaruiTabel();

        return new Scene(root, 1100, 700);
    }

    private void perbaruiTabel() {

        dataTabel.clear();
        dataTabel.addAll(
                SistemPenyewaanKamera.daftarKamera
        );
    }

    private void filterKamera() {

        String kataKunci = txtCari.getText().toLowerCase();
        String statusPilihan = cmbStatus.getValue();

        dataTabel.clear();

        for (Kamera kamera : SistemPenyewaanKamera.daftarKamera) {

            boolean cocokKata =
                    kamera.getKode().toLowerCase().contains(kataKunci)
                    || kamera.getMerk().toLowerCase().contains(kataKunci)
                    || kamera.getJenis().toLowerCase().contains(kataKunci);

            boolean cocokStatus =
                    statusPilihan.equals("Semua")
                    || (statusPilihan.equals("Tersedia")
                        && kamera.isTersedia())
                    || (statusPilihan.equals("Disewa")
                        && !kamera.isTersedia());

            if (cocokKata && cocokStatus) {
                dataTabel.add(kamera);
            }
        }

        lblStatus.setText(
                "Jumlah kamera ditemukan: " + dataTabel.size()
        );
    }

    private boolean muatDataGUI() {
        return SistemPenyewaanKamera.muatDataObjek();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
