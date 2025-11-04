// Presents sample finance metrics and charts on the dashboard.
package org.example.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.*;


// Populates finance dashboard widgets with placeholder content.
public class FinanceDashboardController {

    @FXML
    private Label totalRevenueLabel;

    @FXML
    private Label totalExpensesLabel;

    @FXML
    private Label netProfitLabel;

    @FXML
    private Label cashFlowLabel;

    @FXML
    private Label revenueChangeLabel;

    @FXML
    private Label expenseChangeLabel;

    @FXML
    private Label profitChangeLabel;

    @FXML
    private Label cashFlowChangeLabel;

    @FXML
    private ProgressBar budgetProgress1;

    @FXML
    private ProgressBar budgetProgress2;

    @FXML
    private ProgressBar budgetProgress3;

    @FXML
    private Label budgetLabel1;

    @FXML
    private Label budgetLabel2;

    @FXML
    private Label budgetLabel3;

    @FXML
    private Label budgetAmount1;

    @FXML
    private Label budgetAmount2;

    @FXML
    private Label budgetAmount3;

    @FXML
    private LineChart<String, Number> revenueChart;

    @FXML
    private PieChart expenseChart;

    @FXML
    private VBox recentTransactionsList;

    @FXML
    private void initialize() {
        loadFinancialMetrics();
        loadBudgetOverview();
        loadCharts();
        loadRecentTransactions();
    }

    private void loadFinancialMetrics() {
        // Placeholder values until backend integration is available.
        totalRevenueLabel.setText("$125,430");
        totalExpensesLabel.setText("$89,210");
        netProfitLabel.setText("$36,220");
        cashFlowLabel.setText("$42,180");

        revenueChangeLabel.setText("+12.5%");
        revenueChangeLabel.getStyleClass().add("metric-change-positive");

        expenseChangeLabel.setText("+8.3%");
        expenseChangeLabel.getStyleClass().add("metric-change-negative");

        profitChangeLabel.setText("+18.7%");
        profitChangeLabel.getStyleClass().add("metric-change-positive");

        cashFlowChangeLabel.setText("+15.2%");
        cashFlowChangeLabel.getStyleClass().add("metric-change-positive");
    }

    private void loadBudgetOverview() {
        // Marketing Budget
        budgetLabel1.setText("Marketing");
        budgetAmount1.setText("$8,500 / $10,000");
        budgetProgress1.setProgress(0.85);
        budgetProgress1.getStyleClass().add("budget-progress-warning");

        // Operations Budget
        budgetLabel2.setText("Operations");
        budgetAmount2.setText("$15,200 / $20,000");
        budgetProgress2.setProgress(0.76);

        // R&D Budget
        budgetLabel3.setText("R&D");
        budgetAmount3.setText("$22,800 / $25,000");
        budgetProgress3.setProgress(0.91);
        budgetProgress3.getStyleClass().add("budget-progress-danger");
    }

    private void loadCharts() {
        // Builds placeholder data until server-driven charts are implemented.
        ObservableList<PieChart.Data> expenseData = FXCollections.observableArrayList(
                new PieChart.Data("Salaries", 45),
                new PieChart.Data("Marketing", 20),
                new PieChart.Data("Operations", 15),
                new PieChart.Data("R&D", 12),
                new PieChart.Data("Other", 8)
        );
        expenseChart.setData(expenseData);
        expenseChart.setTitle("Expense Distribution");
    }

    private void loadRecentTransactions() {
        // Placeholder list until the backend supplies recent transaction data.
        recentTransactionsList.getChildren().clear();

        Label placeholder = new Label("Recent transactions will appear here");
        placeholder.getStyleClass().add("metric-label");
        recentTransactionsList.getChildren().add(placeholder);
    }

    @FXML
    private void handleAddTransaction() {
        System.out.println("Add Transaction clicked");
    }

    @FXML
    private void handleViewAllTransactions() {
        System.out.println("View All Transactions clicked");
    }

    @FXML
    private void handleExportReport() {
        System.out.println("Export Report clicked");
    }
}