package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableArray;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Customer;

import java.util.ArrayList;

public class CustomerController {
    public TextField txtName;
    public TextField txtCity;
    public TableColumn colName;
    public TableColumn colCity;
    public TableView tblCustomerViewTable;

    ArrayList<Customer> customerArrayList = new ArrayList<>();

    public void btnAddOnAction(ActionEvent actionEvent) {

        String userName = txtName.getText();
        System.out.println(userName);

        String city = txtCity.getText();
        System.out.println(city);

        Customer customer = new Customer(userName, city);
        System.out.println("object created : "+ customer);
        customerArrayList.add(customer);
        System.out.println("ArrayList: "+ customerArrayList);


    }


    public void btnLoadTableOnAction(ActionEvent actionEvent) {
        loadTable();
    }

    private void loadTable(){
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colCity.setCellValueFactory(new PropertyValueFactory<>("city"));

        ObservableList<Customer> customerObservableList = FXCollections.observableArrayList();

        customerArrayList.forEach(customer -> {
            customerObservableList.add(customer);
        });
        tblCustomerViewTable.setItems(customerObservableList);
    }
}
