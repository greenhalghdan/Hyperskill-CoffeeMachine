package machine;

import java.util.ArrayList;
import java.util.Scanner;

public class CoffeeMachine {
    public static void main(String[] args) {
        Machine machine = new Machine(120, 540, 400, 550, 9, 10);
        CliUserInterface cliUserInterface = new CliUserInterface(machine);
        cliUserInterface.mainLoop();
    }
}
class Machine{
    private int coffeeLevel;
    private int milkLevel;
    private int waterLevel;
    private int money;
    private int cups;
    private int cleaningInterval;
    private int drinksMade = 0;
    public Machine(int coffeeLevel, int milkLevel, int waterLevel){
        this.coffeeLevel = coffeeLevel;
        this.milkLevel = milkLevel;
        this.waterLevel = waterLevel;
    }
    public Machine(int coffeeLevel, int milkLevel, int waterLevel, int money, int cups, int cleaningInterval){
        this.coffeeLevel = coffeeLevel;
        this.milkLevel = milkLevel;
        this.waterLevel = waterLevel;
        this.money = money;
        this.cups = cups;
        this.cleaningInterval = cleaningInterval;
    }
    public boolean doesMachineNeedCleaning(){
        return drinksMade == cleaningInterval;
    }
    public void makeDrinks(
            int requiredCoffee,
            int requiredMilk,
            int requiredWater,
            int requiredCups,
            int money){
        boolean checkRecources = remainingCups(requiredCoffee, requiredMilk, requiredWater, requiredCups);

        if (checkRecources){
            coffeeLevel -= requiredCoffee;
            milkLevel -= requiredMilk;
            waterLevel -= requiredWater;
            cups -= requiredCups;
            this.money += money;
            System.out.println("I have enough resources, making you a coffee!");
            drinksMade++;
        }
    }
    private boolean remainingCups(int requiredCoffee,
                              int requiredMilk,
                              int requiredWater,
                              int requiredCups){
        if (requiredCups > cups){
            System.out.println("Sorry, not enough cups!");
            return false;
        }
        if (requiredCoffee > coffeeLevel){
            System.out.println("Sorry, not enough coffee!");
            return false;
        }
        if (requiredMilk > milkLevel){
            System.out.println("Sorry, not enough milk!");
            return false;
        } if ( requiredWater > waterLevel){
            System.out.println("Sorry, not enough water!");
            return false;
        }
        return true;
    }
    public void machineLevels(){
        System.out.println("The coffee machine has:");
        System.out.println(waterLevel +" ml of water");
        System.out.println(milkLevel + " ml of milk");
        System.out.println(coffeeLevel + " g of coffee beans");
        System.out.println(cups + " disposable cups");
        System.out.println("$" + money + " of money");
    }
    public void fillMachine(int coffee, int milk, int water, int cups){
        this.coffeeLevel += coffee;
        this.milkLevel += milk;
        this.waterLevel += water;
        this.cups += cups;
    }
    public int getMoney(){
        return money;
    }
    public void setMoney(int money){
        this.money = money;
    }
    public void cleanMachine(){
        drinksMade = 0;
        System.out.println("I have been cleaned!");
    }
}
class cupOfCoffee{
    int water;
    int milk;
    int coffeeBeans;
    int cost;

    public cupOfCoffee(int water, int coffeeBeans, int cost) {
        this.water = water;
        this.coffeeBeans = coffeeBeans;
        this.cost = cost;
    }

    public cupOfCoffee(int water, int milk, int coffeeBeans, int cost) {
        this.water = water;
        this.milk = milk;
        this.coffeeBeans = coffeeBeans;
        this.cost = cost;
    }

    public int getWater() {
        return water;
    }
    public void setWater(int water) {
        this.water = water;
    }
    public int getMilk() {
        return milk;
    }
    public void setMilk(int milk) {
        this.milk = milk;
    }
    public int getCoffeeBeans() {
        return coffeeBeans;
    }
    public void setCoffeeBeans(int coffeeBeans) {
        this.coffeeBeans = coffeeBeans;
    }
    public int getCost() {
        return cost;
    }
    public void setCost(int cost) {
        this.cost = cost;
    }
}
class Order {
    private ArrayList<cupOfCoffee> drinksOrder;
    private int neededWater = 0;
    private int neededMilk = 0;
    private int neededCoffeeBeans = 0;
    private int neededCups = 0;
    private int orderCost;
    Machine machine;

    public Order(ArrayList<cupOfCoffee> drinksOrder, Machine machine){
        this.drinksOrder = drinksOrder;
        this.machine = machine;
        for (cupOfCoffee drink : drinksOrder) {
            neededCoffeeBeans += drink.getCoffeeBeans();
            neededMilk += drink.getMilk();
            neededWater += drink.getWater();
            neededCups += 1;
            orderCost += drink.getCost();
        }
    }
    public void getRequiredIngredients() {
        System.out.println("For " + drinksOrder.size() + " cups of coffee you will need: ");
        System.out.println(neededWater + " ml of water");
        System.out.println(neededMilk + " ml of milk");
        System.out.println(neededCoffeeBeans + " g of coffee beans");
    }
    public void makeDrinks(){
        machine.makeDrinks(neededCoffeeBeans,neededMilk,neededWater,neededCups,orderCost);
    }
}
class espresso extends cupOfCoffee{
    public espresso() {
        super(250,16,4);
    }
}
class latte extends cupOfCoffee{
    public latte() {
        super(350,75,20,7);
    }
}
class cappuccino extends cupOfCoffee {
    public cappuccino(){
        super(200,100, 12,6);
    }
}
class CliUserInterface{
    Scanner scanner = new Scanner(System.in);
    Machine machine;
    CliUserInterface(Machine machine){
        this.machine = machine;
    }
    public void mainLoop(){
        boolean running = true;
        while (running) {
            System.out.println("Write action (buy, fill, take, clean, remaining, exit):");
            String action = scanner.nextLine();
            switch (action.toLowerCase()) {
                case "buy":
                    buy();
                    break;
                case "fill":
                    fill();
                    break;
                case "take":
                    take();
                    break;
                case "remaining":
                    machine.machineLevels();
                    break;
                case "exit":
                    running = false;
                    break;
                case "clean":
                    machine.cleanMachine();
                    break;
            }
        }
    }
    private void buy(){
        if (machine.doesMachineNeedCleaning()){
            System.out.println("I need cleaning!");
        } else {
            System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back - to main menu:: ");
            String drinkChoice = scanner.nextLine();
            ArrayList<cupOfCoffee> order = new ArrayList<>();
            int numberOfCups = 1;
            for (int i = 0; i < numberOfCups; i++) {
                switch (drinkChoice.toLowerCase()) {
                    case "1":
                        order.add(new espresso());
                        break;
                    case "2":
                        order.add(new latte());
                        break;
                    case "3":
                        order.add(new cappuccino());
                        break;
                    case "back":
                        break;
                }
            }
            Order drinksOrder = new Order(order, machine);
            drinksOrder.makeDrinks();
        }
    }
    private void fill(){
        System.out.println("Write how many ml of water the coffee machine has:");
        int water = scanner.nextInt();
        System.out.println("Write how many ml of milk the coffee machine has:");
        int milk = scanner.nextInt();
        System.out.println("Write how many grams of coffee beans the coffee machine has:");
        int coffeeBeans = scanner.nextInt();
        System.out.println("Write how many disposable cups you want to add: ");
        int cups = scanner.nextInt();
        machine.fillMachine(
                coffeeBeans,milk,water,cups
        );
        scanner.nextLine();
    }
    private void take(){
        System.out.println("I gave you $" + machine.getMoney());
        machine.setMoney(0);
        System.out.println();
    }
}
