package com.example;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

/**
 * Created by IntelliJ IDEA.
 * Project : spring-boot-vaadin
 * User: hendisantika
 * Email: hendisantika@gmail.com
 * Telegram : @hendisantika34
 * Link : s.id/hendisantika
 * Date: 01/12/26
 * Time: 16.03
 */
@Route("")
@PageTitle("Customers")
public class VaadinUI extends VerticalLayout {

    private final CustomerService service;

    private final Binder<Customer> binder = new Binder<>(Customer.class);

    private final Grid<Customer> grid = new Grid<>(Customer.class, false);
    private final TextField firstName = new TextField("First name");
    private final TextField lastName = new TextField("Last name");
    private final Button save = new Button("Save", e -> saveCustomer());

    private Customer customer;

    public VaadinUI(CustomerService service) {
        this.service = service;

        grid.addColumn(Customer::getFirstName).setHeader("First name");
        grid.addColumn(Customer::getLastName).setHeader("Last name");
        grid.asSingleSelect().addValueChangeListener(e -> updateForm());

        binder.bindInstanceFields(this);

        add(grid, firstName, lastName, save);
        updateGrid();
    }

    private void updateGrid() {
        grid.setItems(service.findAll());
        setFormVisible(false);
    }

    private void updateForm() {
        if (grid.asSingleSelect().isEmpty()) {
            setFormVisible(false);
        } else {
            customer = grid.asSingleSelect().getValue();
            binder.setBean(customer);
            setFormVisible(true);
        }
    }

    private void setFormVisible(boolean visible) {
        firstName.setVisible(visible);
        lastName.setVisible(visible);
        save.setVisible(visible);
    }

    private void saveCustomer() {
        service.update(customer);
        updateGrid();
    }

}
