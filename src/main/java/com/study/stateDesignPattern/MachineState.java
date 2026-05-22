package com.study.stateDesignPattern;

import com.study.Coin;
import com.study.Item;
import com.study.VendingMachine;

import java.util.List;

public interface MachineState {
    void clickOnInsertCoinButton(VendingMachine vendingMachine) throws Exception;
    void clickOnStartProductSelectionButton(VendingMachine vendingMachine) throws Exception;
    void insertCoin(VendingMachine vendingMachine, Coin coin) throws Exception;
    void chooseProduct(VendingMachine vendingMachine, int codeNumber) throws Exception;
    int getChange(int returnChangeMoney) throws Exception;
    Item dispenseProduct(VendingMachine vendingMachine, int codeNumber) throws Exception;
    List<Coin> refundFullMoney(VendingMachine vendingMachine) throws Exception;
//    void updateInventory(VendingMachine vendingMachine, Item item, int codeNumber) throws Exception; // will not be used so commenting
}
