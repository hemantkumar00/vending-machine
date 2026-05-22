package com.study.stateDesignPattern;

import com.study.Coin;
import com.study.Item;
import com.study.VendingMachine;

import java.util.List;

public class IdleState implements MachineState {
    @Override
    public void clickOnInsertCoinButton(VendingMachine vendingMachine) throws Exception {
        vendingMachine.state = new HasMoneyState();
    }

    @Override
    public void clickOnStartProductSelectionButton(VendingMachine vendingMachine) throws Exception {
        throw new Exception("First need to click on insert coin button");
    }

    @Override
    public void insertCoin(VendingMachine vendingMachine, Coin coin) throws Exception {
        throw new Exception("First need to click on insert coin button");
    }

    @Override
    public void chooseProduct(VendingMachine vendingMachine, int codeNumber) throws Exception {
        throw new Exception("First need to click on insert coin button");
    }

    @Override
    public int getChange(int returnChangeMoney) throws Exception {
        throw new Exception("First need to click on insert coin button");
    }

    @Override
    public Item dispenseProduct(VendingMachine vendingMachine, int codeNumber) throws Exception {
        throw new Exception("First need to click on insert coin button");
    }

    @Override
    public List<Coin> refundFullMoney(VendingMachine vendingMachine) throws Exception {
        throw new Exception("First need to give some money to take buddy");
    }
}
