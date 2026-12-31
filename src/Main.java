import inventory.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    /**
     * 재고 카테고리 입력값 검증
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
     * @param inputNumber
     * @return boolean(true: 성공, false: 실패)
     */
    public static boolean validMenuNumber(int inputNumber, Message message) {
        // [검증] 올바른 입력 값인지 검증(1 ~ 4)
        if (1 <= inputNumber && inputNumber <= 4) {
            return true;
        } else {
            message.validMenuError();
            return false;
        }
    }

    //TODO 알콜 클래스로 넘기기
    public static Alcohol createAlcohol(Scanner sc, Message message) {
        message.askProductName();
        String productName = sc.nextLine();

        message.askReceivedDate();
        String receivedDate = sc.nextLine();

        message.askInventoryQuantity();
        int inventoryQuantity = sc.nextInt();

        message.askProductPrice();
        long productPrice = sc.nextLong();

        message.askExpirationDate();
        String expirationDate = sc.nextLine();

        message.askAlcoholContent();
        int alcoholContent = sc.nextInt();

        message.askVolume();
        int volume = sc.nextInt();

        Alcohol alcohol = new Alcohol(
                productName,
                receivedDate,
                inventoryQuantity,
                productPrice,
                expirationDate,
                alcoholContent,
                volume
        );

        return alcohol;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Message message = new Message();

        List<Alcohol> alcoholList = new ArrayList<>(); // 재고 종류 저장
        List<Drink> drinkList = new ArrayList<>();
        List<Frozen> frozenList = new ArrayList<>();
        List<Cold> coldList = new ArrayList<>();

        boolean whileFlag = true;
        while(whileFlag){
            message.showMenu();
            message.startSystemMessage();

            message.askMenuNumber();
            int inputNumber = sc.nextInt();

            switch (inputNumber) {
                case 1 -> {
                    // 재고 확인 로직
                    boolean categoryFlag = true;
                    while (categoryFlag) {
                        message.showCategory();
                        message.askCategory();
                        int categoryNumber = sc.nextInt();

                        InventoryCategory inventoryCategory = validInventoryCategory(categoryNumber);
                        switch (inventoryCategory) {
                            case ALCOHOL -> {
                                // 알콜 재고 확인 로직
                                categoryFlag = false;
                            }
                            case DRINK -> {
                                // 음료 재고 확인 로직
                                categoryFlag = false;
                            }
                            case FROZEN -> {
                                // 냉동 재고 확인 로직
                                categoryFlag = false;
                            }
                            case COLD -> {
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
                        int categoryNumber = sc.nextInt();

                        InventoryCategory inventoryCategory = validInventoryCategory(categoryNumber);
                        switch (inventoryCategory) {
                            case ALCOHOL -> {
                                // 알콜 생성 로직
                                Alcohol alcohol = createAlcohol(sc, message);
                                alcoholList.add(alcohol);
                                categoryFlag = false;
                            }
                            case DRINK -> {
                                // 음료 생성 로직
                                categoryFlag = false;
                            }
                            case FROZEN -> {
                                // 냉동 생성 로직
                                categoryFlag = false;
                            }
                            case COLD -> {
                                // 냉장 생성 로직
                                categoryFlag = false;
                            }
                            case ERROR -> {
                                message.validCategoryError();
                                // 다른 입력이 들어오는 경우
                            }
                        }
                    }
                }
                case 3 -> {
                    // 출고 로직
                }
                case 4 -> {
                    // 유통기한 로직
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
