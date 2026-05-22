package com.study;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        System.out.println("Hello welcome to my Vending Machine");
        try{
            VendingMachine vendingMachine = new VendingMachine();
            setUpItems(vendingMachine);
            displayVendingMachine(vendingMachine);


            System.out.println("Customer 1: Inserted 10 and 5 coins and choose code number 101");
            vendingMachine.state.clickOnInsertCoinButton(vendingMachine);
            vendingMachine.state.insertCoin(vendingMachine, Coin.DIME);
            vendingMachine.state.insertCoin(vendingMachine, Coin.NICKEL);
            vendingMachine.state.clickOnStartProductSelectionButton(vendingMachine);
            vendingMachine.state.chooseProduct(vendingMachine, 101);
            Item item = vendingMachine.state.dispenseProduct(vendingMachine, 101);
            System.out.println("Customer 1: Received " + item.type);

        } catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    private static void setUpItems(VendingMachine vendingMachine) throws Exception {
        int itemTray = 101;
        for(int i = 0; i < 10; i++) {
            Item item = new Item();
            if (i < 3) {
                item.price = 10;
                item.type = ItemType.COKE;
            } else if (i < 5) {
                item.price = 5;
                item.type = ItemType.PEPSI;
            } else if (i < 7) {
                item.price = 7;
                item.type = ItemType.SODA;
            } else {
                item.price = 8;
                item.type = ItemType.JUICE;
            }
            vendingMachine.inventory.addItem(item, itemTray);
            itemTray++;
        }
    }
    private static void displayVendingMachine(VendingMachine vendingMachine) throws Exception {
        for(int i = 0; i < 3; i++) {
            System.out.println("Code Number: " + vendingMachine.inventory.itemSelves[i].codeNumber + " Item Type: " + vendingMachine.inventory.itemSelves[i].item.type + " Price: " + vendingMachine.inventory.itemSelves[i].item.price);
        }
        System.out.println("-----------------------------");
        for(int i = 3; i < 5; i++) {
            System.out.println("Code Number: " + vendingMachine.inventory.itemSelves[i].codeNumber + " Item Type: " + vendingMachine.inventory.itemSelves[i].item.type + " Price: " + vendingMachine.inventory.itemSelves[i].item.price);
        }
        System.out.println("-----------------------------");
        for(int i = 5; i < 7; i++) {
            System.out.println("Code Number: " + vendingMachine.inventory.itemSelves[i].codeNumber + " Item Type: " + vendingMachine.inventory.itemSelves[i].item.type + " Price: " + vendingMachine.inventory.itemSelves[i].item.price);
        }
        System.out.println("-----------------------------");
        for(int i = 7; i < 10; i++) {
            System.out.println("Code Number: " + vendingMachine.inventory.itemSelves[i].codeNumber + " Item Type: " + vendingMachine.inventory.itemSelves[i].item.type + " Price: " + vendingMachine.inventory.itemSelves[i].item.price);
        }
    }
}
