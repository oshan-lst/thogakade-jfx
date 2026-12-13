package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Customer;

import java.util.ArrayList;
import java.util.Observable;

public class customerController {
    public TextField txtName;
    public TextField txtCity;
    public TableColumn tblViewName;
    public TableColumn tblViewCity;
    public TableView tblCustomerData;

    ArrayList<Customer> customerArrayList = new ArrayList<>();

    public void loadDataOnAction(ActionEvent actionEvent) {
        loadTable();
    }

    public void addDataOnAction(ActionEvent actionEvent) {
        String userName = txtName.getText();
        System.out.println(userName);
        String city = txtCity.getText();
        System.out.println(city);

        //crete object

        Customer customer = new Customer(userName,city);

        System.out.println("object created: " + customer);
        customerArrayList.add(customer);
        System.out.println(customerArrayList);
    }

    private void loadTable(){
        tblViewName.setCellValueFactory(new PropertyValueFactory<>("txtName"));
        tblViewCity.setCellValueFactory(new PropertyValueFactory<>("txtCity"));

        ObservableList<Customer>customerObservableList = FXCollections.observableArrayList();
        customerArrayList.forEach(customer -> {
            customerObservableList.add(customer);
        });
        tblCustomerData.setItems(customerObservableList);
    }
}


