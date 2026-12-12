package cl.duoc.tomasestudio.tomasestudio;

import cl.duoc.tomasestudio.tomasestudio.dao.ArtistaDAO;
import cl.duoc.tomasestudio.tomasestudio.dao.ProyectoAudioDAO;
import cl.duoc.tomasestudio.tomasestudio.model.Artista;
import cl.duoc.tomasestudio.tomasestudio.model.EstadoProyecto;
import cl.duoc.tomasestudio.tomasestudio.model.GrabacionSesion;
import cl.duoc.tomasestudio.tomasestudio.model.MezclaMaster;
import cl.duoc.tomasestudio.tomasestudio.model.ProyectoAudio;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class MainController {

    @FXML private TextField txtCodigo;
    @FXML private TextField txtTitulo;
    @FXML private ComboBox<Artista> cmbArtista;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private ComboBox<EstadoProyecto> cmbEstado;
    @FXML private DatePicker dpFechaEntrega;
    @FXML private TextField txtHoras;
    @FXML private TextField txtTarifa;
    @FXML private TextField txtPistas;
    @FXML private ComboBox<String> cmbFormato;
    @FXML private ComboBox<String> cmbSala;
    @FXML private CheckBox chkIngeniero;
    @FXML private Label lblMensaje;

    @FXML private TableView<ProyectoAudio> tblProyectos;
    @FXML private TableColumn<ProyectoAudio, String> colCodigo;
    @FXML private TableColumn<ProyectoAudio, String> colTitulo;
    @FXML private TableColumn<ProyectoAudio, String> colArtista;
    @FXML private TableColumn<ProyectoAudio, String> colTipo;
    @FXML private TableColumn<ProyectoAudio, String> colEstado;
    @FXML private TableColumn<ProyectoAudio, String> colCosto;
    @FXML private TextArea txtResumen;

    private final ArtistaDAO artistaDAO = new ArtistaDAO();
    private final ProyectoAudioDAO proyectoDAO = new ProyectoAudioDAO();
    private final ObservableList<ProyectoAudio> proyectosObs = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList("Mezcla y master", "Grabación en sesión"));
        cmbTipo.getSelectionModel().selectFirst();

        cmbEstado.setItems(FXCollections.observableArrayList(EstadoProyecto.values()));
        cmbEstado.getSelectionModel().selectFirst();

        cmbFormato.setItems(FXCollections.observableArrayList("WAV", "AIFF", "MP3"));
        cmbFormato.getSelectionModel().selectFirst();

        cmbSala.setItems(FXCollections.observableArrayList("Sala A", "Sala B", "Vocal booth"));
        cmbSala.getSelectionModel().selectFirst();

        dpFechaEntrega.setValue(LocalDate.now().plusDays(7));

        configurarCamposPorTipo();
        cmbTipo.valueProperty().addListener((obs, oldVal, newVal) -> configurarCamposPorTipo());

        colCodigo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCodigo()));
        colTitulo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTitulo()));
        colArtista.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue().getArtista() != null ? data.getValue().getArtista().getNombreArtistico() : ""
        ));
        colTipo.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue() instanceof MezclaMaster ? "Mezcla y master" : "Grabación en sesión"
        ));
        colEstado.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue().getEstado() != null ? data.getValue().getEstado().toString() : ""
        ));
        colCosto.setCellValueFactory(data -> new SimpleStringProperty(
                String.format("$%,.0f", data.getValue().calcularCostoEstimado())
        ));

        tblProyectos.setItems(proyectosObs);
        tblProyectos.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                txtResumen.setText(newSel.generarResumenEntrega());
            } else {
                txtResumen.clear();
            }
        });

        cargarDatos();
    }

    private void configurarCamposPorTipo() {
        boolean esMezcla = "Mezcla y master".equals(cmbTipo.getValue());
        txtPistas.setDisable(!esMezcla);
        cmbFormato.setDisable(!esMezcla);
        cmbSala.setDisable(esMezcla);
        chkIngeniero.setDisable(esMezcla);
    }

    @FXML
    protected void onRefrescar() {
        cargarDatos();
    }

    private void cargarDatos() {
        try {
            List<Artista> artistas = artistaDAO.listarTodos();
            cmbArtista.setItems(FXCollections.observableArrayList(artistas));
            if (!artistas.isEmpty() && cmbArtista.getValue() == null) {
                cmbArtista.getSelectionModel().selectFirst();
            }

            proyectosObs.setAll(proyectoDAO.listarTodos());
            lblMensaje.setText("Datos sincronizados desde MySQL.");
        } catch (SQLException e) {
            lblMensaje.setText("Aviso BD: " + e.getMessage());
        }
    }

    @FXML
    protected void onGuardarProyecto() {
        try {
            Artista artista = cmbArtista.getValue();
            if (artista == null) {
                throw new IllegalArgumentException("Selecciona un artista");
            }

            int horas = Integer.parseInt(txtHoras.getText().trim());
            double tarifa = Double.parseDouble(txtTarifa.getText().trim());
            EstadoProyecto estado = cmbEstado.getValue();
            LocalDate fecha = dpFechaEntrega.getValue();

            ProyectoAudio nuevoProyecto;
            if ("Mezcla y master".equals(cmbTipo.getValue())) {
                int pistas = Integer.parseInt(txtPistas.getText().trim());
                String formato = cmbFormato.getValue();
                nuevoProyecto = new MezclaMaster(
                        0,
                        txtCodigo.getText(),
                        txtTitulo.getText(),
                        artista,
                        estado,
                        fecha,
                        horas,
                        tarifa,
                        pistas,
                        formato
                );
            } else {
                String sala = cmbSala.getValue();
                boolean ingeniero = chkIngeniero.isSelected();
                nuevoProyecto = new GrabacionSesion(
                        0,
                        txtCodigo.getText(),
                        txtTitulo.getText(),
                        artista,
                        estado,
                        fecha,
                        horas,
                        tarifa,
                        sala,
                        ingeniero
                );
            }

            proyectoDAO.guardar(nuevoProyecto);
            limpiarFormulario();
            cargarDatos();
            lblMensaje.setText("Proyecto guardado correctamente: " + nuevoProyecto.getCodigo());

        } catch (NumberFormatException e) {
            lblMensaje.setText("Error: revisa que horas, tarifa y pistas sean números válidos.");
        } catch (IllegalArgumentException | IllegalStateException | SQLException e) {
            lblMensaje.setText(e.getMessage());
        }
    }

    private void limpiarFormulario() {
        txtCodigo.clear();
        txtTitulo.clear();
        txtHoras.clear();
        txtTarifa.clear();
        txtPistas.clear();
        chkIngeniero.setSelected(false);
    }
}