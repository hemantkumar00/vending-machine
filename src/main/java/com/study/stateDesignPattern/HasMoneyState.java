package com.study.stateDesignPattern;

import com.study.Coin;
import com.study.Item;
import com.study.VendingMachine;

import java.util.List;

public class HasMoneyState implements MachineState {
    @Override
    public void clickOnInsertCoinButton(VendingMachine vendingMachine) throws Exception {
        throw new Exception("Already in State you want to click on");
    }

    @Override
    public void clickOnStartProductSelectionButton(VendingMachine vendingMachine) throws Exception {
        vendingMachine.state = new SelectionState();
    }

    @Override
    public void insertCoin(VendingMachine vendingMachine, Coin coin) throws Exception {
        vendingMachine.coins.add(coin);
    }

    @Override
    public void chooseProduct(VendingMachine vendingMachine, int codeNumber) throws Exception {
        throw new Exception("First need to click on start product selection button");
    }

    @Override
    public int getChange(int returnChangeMoney) throws Exception {
        throw new Exception("First need to click on start product selection button");
    }

    @Override
    public Item dispenseProduct(VendingMachine vendingMachine, int codeNumber) throws Exception {
        throw new Exception("First need to click on start product selection button");
    }

    @Override
    public List<Coin> refundFullMoney(VendingMachine vendingMachine) throws Exception {
        List<Coin> coins = vendingMachine.coins;
        vendingMachine.coins = List.of();
        vendingMachine.state = new IdleState();
        vendingMachine.currentItem = null;
        return coins;
    }
}
