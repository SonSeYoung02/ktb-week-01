import inventory.*;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Main {
    /**
     * 재고 카테고리 입력값 검증
     * @param categoryNumber 카테고리 숫자(1~4)
     * @return InventoryCategory(Enum 값)
     */
    public static InventoryCategory validInventoryCategory(int categoryNumber) {
        if (categoryNumber == 1) {  // 주류
            return InventoryCategory.ALCOHOL;
        } else if (categoryNumber == 2) {   // 음료
            return InventoryCategory.DRINK;
        } else if (categoryNumber == 3) {   // 냉동
            return InventoryCategory.FROZEN;
        } else if (categoryNumber == 4) {   // 냉장
            return InventoryCategory.COLD;
        } else {// 이외의 값
            return InventoryCategory.ERROR;
        }
    }

    /**
     * 메뉴 입력값 검증
     * @param inputNumber 사용자 입력값
     * @return boolean(true: 성공, false: 실패)
     */
    public static boolean validMenuNumber(int inputNumber, Message message) {
        // [검증] 올바른 입력 값인지 검증(1 ~ 5)
        if (1 <= inputNumber && inputNumber <= 5) {
            return true;
        } else {
            message.validMenuError();
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Message message = new Message();

        List<Alcohol> alcoholList = new LinkedList<>();  // 알콜 재고 저장
        List<Drink> drinkList = new LinkedList<>();      // 음료 재고 저장
        List<Frozen> frozenList = new LinkedList<>();    // 냉동 재고 저장
        List<Cold> coldList = new LinkedList<>();        // 냉장 재고 저장

        boolean whileFlag = true;
        while(whileFlag){
            message.showMenu();
            message.startSystemMessage();

            message.askMenuNumber();
            int inputNumber = Integer.parseInt(sc.nextLine());
            validMenuNumber(inputNumber, message);

            switch (inputNumber) {
                case 1 -> {
                    // 재고 확인 로직
                    boolean categoryFlag = true;
                    while (categoryFlag) {
                        message.showCategory();
                        message.askCategory();
                        int categoryNumber = Integer.parseInt(sc.nextLine());

                        InventoryCategory inventoryCategory = validInventoryCategory(categoryNumber);
                        switch (inventoryCategory) {
                            case ALCOHOL -> {
                                // 알콜 재고 확인 로직
                                if (alcoholList.isEmpty()) {
                                    message.emptyInventoryQuantity();
                                } else {
                                    message.showAlcoholInventory(alcoholList);
                                }
                                categoryFlag = false;
                            }
                            case DRINK -> {
                                // 음료 재고 확인 로직
                                if (drinkList.isEmpty()) {
                                    message.emptyInventoryQuantity();
                                } else {
                                    message.showDrinkInventory(drinkList);
                                }
                                categoryFlag = false;
                            }
                            case FROZEN -> {
                                // 냉동 재고 확인 로직
                                if (frozenList.isEmpty()) {
                                    message.emptyInventoryQuantity();
                                } else {
                                    message.showFrozenInventory(frozenList);
                                }
                                categoryFlag = false;
                            }
                            case COLD -> {
                                if (frozenList.isEmpty()) {
                                    message.emptyInventoryQuantity();
                                } else {
                                    message.showColdInventory(coldList);
                                }
                                // 냉장 재고 확인 로직
                                categoryFlag = false;
                            }
                            case ERROR -> {
                                // 다른 입력이 들어오는 경우
                                message.validCategoryError();
                            }
                        }
                    }
                }
                case 2 -> {
                    // 입고 로직
                    boolean categoryFlag = true;
                    while (categoryFlag) {
                        message.showCategory();
                        message.askCategory();
                        int categoryNumber = Integer.parseInt(sc.nextLine());

                        InventoryCategory inventoryCategory = validInventoryCategory(categoryNumber);
                        switch (inventoryCategory) {
                            case ALCOHOL -> {
                                // 알콜 생성 로직
                                message.askProductName();
                                String productName = sc.nextLine();

                                message.askReceivedDate();
                                String receivedDate = sc.nextLine();

                                message.askInventoryQuantity();
                                int inventoryQuantity = Integer.parseInt(sc.nextLine());

                                message.askProductPrice();
                                long productPrice = Long.parseLong(sc.nextLine());

                                message.askExpirationDate();
                                String expirationDate = sc.nextLine();

                                message.askAlcoholContent();
                                int alcoholContent = Integer.parseInt(sc.nextLine());

                                message.askVolume();
                                int volume = Integer.parseInt(sc.nextLine());

                                Alcohol alcohol = new Alcohol(
                                        productName,
                                        receivedDate,
                                        inventoryQuantity,
                                        productPrice,
                                        expirationDate,
                                        alcoholContent,
                                        volume
                                );
                                alcoholList.add(alcohol);

                                categoryFlag = false;
                            }
                            case DRINK -> {
                                // 음료 생성 로직
                                message.askProductName();
                                String productName = sc.nextLine();

                                message.askReceivedDate();
                                String receivedDate = sc.nextLine();

                                message.askInventoryQuantity();
                                int inventoryQuantity = Integer.parseInt(sc.nextLine());

                                message.askProductPrice();
                                long productPrice = Long.parseLong(sc.nextLine());

                                message.askExpirationDate();
                                String expirationDate = sc.nextLine();

                                message.askVolume();
                                int volume = Integer.parseInt(sc.nextLine());

                                // 드링크 저장 로직
                                Drink drink = new Drink(
                                        productName,
                                        receivedDate,
                                        inventoryQuantity,
                                        productPrice,
                                        expirationDate,
                                        volume
                                );
                                drinkList.add(drink);

                                categoryFlag = false;
                            }
                            case FROZEN -> {
                                // 냉동 생성 로직
                                message.askProductName();
                                String productName = sc.nextLine();

                                message.askReceivedDate();
                                String receivedDate = sc.nextLine();

                                message.askInventoryQuantity();
                                int inventoryQuantity = Integer.parseInt(sc.nextLine());

                                message.askProductPrice();
                                long productPrice = Long.parseLong(sc.nextLine());

                                message.askExpirationDate();
                                String expirationDate = sc.nextLine();

                                message.askTemperature();
                                int temperature = Integer.parseInt(sc.nextLine());

                                // 냉동 저장 로직
                                Frozen frozen = new Frozen(
                                        productName,
                                        receivedDate,
                                        inventoryQuantity,
                                        productPrice,
                                        expirationDate,
                                        temperature

                                );
                                frozenList.add(frozen);

                                categoryFlag = false;
                            }
                            case COLD -> {
                                // 냉장 생성 로직
                                message.askProductName();
                                String productName = sc.nextLine();

                                message.askReceivedDate();
                                String receivedDate = sc.nextLine();

                                message.askInventoryQuantity();
                                int inventoryQuantity = Integer.parseInt(sc.nextLine());

                                message.askProductPrice();
                                long productPrice = Long.parseLong(sc.nextLine());

                                message.askExpirationDate();
                                String expirationDate = sc.nextLine();

                                message.askTemperature();
                                int temperature = Integer.parseInt(sc.nextLine());

                                // 냉동 저장 로직
                                Cold cold = new Cold(
                                        productName,
                                        receivedDate,
                                        inventoryQuantity,
                                        productPrice,
                                        expirationDate,
                                        temperature
                                );
                                coldList.add(cold);

                                categoryFlag = false;
                            }
                            case ERROR -> {
                                // 다른 입력이 들어오는 경우
                                message.validCategoryError();
                            }
                        }
                    }
                }
                case 3 -> {
                    // 출고 로직
                    boolean categoryFlag = true;
                    while (categoryFlag) {
                        message.showCategory();
                        message.askCategory();
                        int categoryNumber = Integer.parseInt(sc.nextLine());
                        InventoryCategory inventoryCategory = validInventoryCategory(categoryNumber);

                        message.askProductName();
                        String productName = sc.nextLine();
                        switch (inventoryCategory) {
                            case ALCOHOL -> {
                                if (alcoholList.isEmpty()) {
                                    message.emptyInventoryQuantity();
                                }
                                for (Alcohol alcohol : alcoholList) {
                                    if (alcohol.getProductName().equals(productName)) {
                                        alcoholList.remove(alcohol);
                                        message.sendProductDeleteMessage(alcohol.getProductName());
                                        break;
                                    } else {
                                        message.emptyInventoryQuantity();
                                    }
                                }
                                categoryFlag = false;
                            }
                            case DRINK -> {
                                // 음료 재고 확인 로직
                                if (drinkList.isEmpty()) {
                                    message.emptyInventoryQuantity();
                                }
                                for (Drink drink : drinkList) {
                                    if (drink.getProductName().equals(productName)) {
                                        drinkList.remove(drink);
                                        message.sendProductDeleteMessage(drink.getProductName());
                                        break;
                                    } else {
                                        message.emptyInventoryQuantity();
                                    }
                                }
                                categoryFlag = false;
                            }
                            case FROZEN -> {
                                // 냉동 재고 확인 로직
                                if (frozenList.isEmpty()) {
                                    message.emptyInventoryQuantity();
                                }
                                for (Frozen frozen : frozenList) {
                                    if (frozen.getProductName().equals(productName)) {
                                        frozenList.remove(frozen);
                                        message.sendProductDeleteMessage(frozen.getProductName());
                                        break;
                                    } else {
                                        message.emptyInventoryQuantity();
                                    }
                                }
                                categoryFlag = false;
                            }
                            case COLD -> {
                                if (coldList.isEmpty()) {
                                    message.emptyInventoryQuantity();
                                }
                                for (Cold cold : coldList) {
                                    if (cold.getProductName().equals(productName)) {
                                        coldList.remove(cold);
                                        message.sendProductDeleteMessage(cold.getProductName());
                                        break;
                                    } else {
                                        message.emptyInventoryQuantity();
                                    }
                                }
                                // 냉장 재고 확인 로직
                                categoryFlag = false;
                            }
                            case ERROR -> {
                                // 다른 입력이 들어오는 경우
                                message.validCategoryError();
                            }
                        }
                    }
                }
                case 4 -> {
                    // 유통기한 확인 로직
                    boolean categoryFlag = true;
                    while (categoryFlag) {
                        message.showCategory();
                        message.askCategory();
                        int categoryNumber = Integer.parseInt(sc.nextLine());

                        InventoryCategory inventoryCategory = validInventoryCategory(categoryNumber);
                        switch (inventoryCategory) {
                            case ALCOHOL -> {
                                if (alcoholList.isEmpty()) {
                                    message.emptyInventoryQuantity();
                                } else {
                                    message.showAlcoholExpirationDate(alcoholList);
                                }
                                categoryFlag = false;
                            }
                            case DRINK -> {
                                // 음료 재고 확인 로직
                                if (drinkList.isEmpty()) {
                                    message.emptyInventoryQuantity();
                                } else {
                                    message.showDrinkExpirationDate(drinkList);
                                }
                                categoryFlag = false;
                            }
                            case FROZEN -> {
                                // 냉동 재고 확인 로직
                                if (frozenList.isEmpty()) {
                                    message.emptyInventoryQuantity();
                                } else {
                                    message.showFrozenExpirationDate(frozenList);
                                }
                                categoryFlag = false;
                            }
                            case COLD -> {
                                if (coldList.isEmpty()) {
                                    message.emptyInventoryQuantity();
                                } else {
                                    message.showColdExpirationDate(coldList);
                                }
                                // 냉장 재고 확인 로직
                                categoryFlag = false;
                            }
                            case ERROR -> {
                                // 다른 입력이 들어오는 경우
                                message.validCategoryError();
                            }
                        }
                    }
                }
                case 5 -> {
                    message.endSystemMessage();
                    whileFlag = false;
                }
                default -> {
                    message.validMenuError();
                }
            }
        }
    }
}
