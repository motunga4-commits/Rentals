package application;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.HashMap;
import java.util.Map;

public class RentalController {
    @FXML private ComboBox<String> customerCombo;
    @FXML private ComboBox<String> genreCombo;
    @FXML private ComboBox<String> movieCombo;
    @FXML private ComboBox<String> borrowedCombo;
    @FXML private ComboBox<String> returnedCombo;

    // Simple data storage to simulate a database
    private Map<String, ObservableList<String>> genreMovies = new HashMap<>();
    private ObservableList<String> borrowedList = FXCollections.observableArrayList();
    private ObservableList<String> returnedList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Mock data for testing
        customerCombo.getItems().addAll("John Doe", "Jane Smith");
        genreCombo.getItems().addAll("Action", "Comedy");

        genreMovies.put("Action", FXCollections.observableArrayList("Mad Max", "John Wick"));
        genreMovies.put("Comedy", FXCollections.observableArrayList("The Hangover", "Superbad"));
    }

    @FXML
    private void handleGenreFilter() {
        // Logic: Selecting a genre shows only those movies
        String selectedGenre = genreCombo.getValue();
        movieCombo.setItems(genreMovies.getOrDefault(selectedGenre, FXCollections.observableArrayList()));
    }

    @FXML
    private void handleSaveRental() {
        // Logic: Clicking "Save" assigns the movie to the customer
        String movie = movieCombo.getValue();
        if (movie != null && !borrowedList.contains(movie)) {
            borrowedList.add(movie);
            borrowedCombo.setItems(borrowedList);
        }
    }

    @FXML
    private void handleReturnMovie() {
        // Logic: Clicking "Return" sets the movie as returned
        String movie = borrowedCombo.getValue();
        if (movie != null) {
            borrowedList.remove(movie);
            returnedList.add(movie);
            returnedCombo.setItems(returnedList);
        }
    }
}
