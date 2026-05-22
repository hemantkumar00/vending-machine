package com.study.stateDesignPattern;

import com.study.Coin;
import com.study.Item;
import com.study.VendingMachine;

import java.util.List;

public class DispenseState implements MachineState{
    @Override
    public void clickOnInsertCoinButton(VendingMachine vendingMachine) throws Exception {
        throw new Exception("Dispensing in progress, cannot insert coin");
    }

    @Override
    public void clickOnStartProductSelectionButton(VendingMachine vendingMachine) throws Exception {
        throw new Exception("Dispensing in progress, cannot start product selection");
    }

    @Override
    public void insertCoin(VendingMachine vendingMachine, Coin coin) throws Exception {
        throw new Exception("Dispensing in progress, cannot insert coin");
    }

    @Override
    public void chooseProduct(VendingMachine vendingMachine, int codeNumber) throws Exception {
        throw new Exception("Dispensing in progress, cannot choose product");
    }

    @Override
    public int getChange(int returnChangeMoney) throws Exception {
        return returnChangeMoney;
    }

    @Override
    public Item dispenseProduct(VendingMachine vendingMachine, int codeNumber) throws Exception {
        if(vendingMachine.currentItem.codeNumber != codeNumber) {
            throw new Exception("Invalid code number");
        }
        int itemPrice = vendingMachine.currentItem.item.price;
        int userProvidedMoney = vendingMachine.coins.stream().mapToInt(coin -> coin.value).sum();
        int amountToReturn = userProvidedMoney - itemPrice;
        if(amountToReturn > 0) {
            int amount = getChange(amountToReturn);
            System.out.println("Returning change: " + amount);
        }
        Item itemToReturn = vendingMachine.currentItem.item;
        vendingMachine.currentItem = null;
        vendingMachine.state = new IdleState();
        vendingMachine.coins.clear();
        return itemToReturn;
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
