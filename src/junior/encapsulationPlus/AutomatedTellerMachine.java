package junior.encapsulationPlus;
import java.util.Scanner;

public class AutomatedTellerMachine {
    private String account;
    private String password;
    private double balance;
    public Scanner scanner;

    public AutomatedTellerMachine(String account, String password, double balance) {
        setAccount(account);
        setPassword(password);
        setBalance(balance);
        this.scanner = new Scanner(System.in);
    }

    public String getAccount() {
        return this.account;
    }

    
    public void setAccount(String account) {
        if (account.length() > 0) {
            this.account = account;
        } else {
            System.out.println("帳號不能為空");
        }
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        if (password.length() > 0) {
            this.password = password;
        } else {
            System.out.println("密碼不能為空");
        }
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("餘額不能為負數");
        }
    }
    private  void  QuickDeposit(){
        while (true) {
            System.out.println("你目前餘額: " + getBalance());
            System.out.println("請輸入提領金額:1000 2.3000 3.5000 4.10000 5.輸入金額 6.離開");
            int getMoney = scanner.nextInt();
                if (getMoney == 1) { 
                    if (getBalance() < 1000) {
                       System.out.println("餘額不足，無法提領1000元");
                     } else {
                        setBalance(getBalance() - 1000);
                            System.out.println("提領成功，當前餘額: " + getBalance());
                             }
                     } else if (getMoney == 2) {
                         if (getBalance() < 3000) {
                                System.out.println("餘額不足，無法提領3000元");
                             } else {
                            setBalance(getBalance() - 3000);
                                 System.out.println("提領成功，當前餘額: " + getBalance());
                                }
                     } else if (getMoney == 3) {
                                if (getBalance() < 5000) {
                                    System.out.println("餘額不足，無法提領5000元");
                                } else {
                                    setBalance(getBalance() - 5000);
                                    System.out.println("提領成功，當前餘額: " + getBalance());
                                }
                     } else if (getMoney == 4) {
                                if (getBalance() < 10000) {
                                    System.out.println("餘額不足，無法提領10000元");
                                } else {
                                    setBalance(getBalance() - 10000);
                                    System.out.println("提領成功，當前餘額: " + getBalance());
                                }
                     } else if (getMoney == 6) {
                                System.out.println("離開提領");
                                break;
                      } else if (getMoney == 5){
                                System.out.println("輸入提款金額:");
                                double amount = scanner.nextDouble();
                                if (amount > 0 && amount <= getBalance()) {
                                    setBalance(getBalance() - amount);
                                    System.out.println("提領成功，當前餘額: " + getBalance());
                                } else {
                                    System.out.println("提領失敗，餘額不足");
                                }
                     } else {
                                System.out.println("無效的選擇，請重新選擇");
                            }
                        }
                    
                        }
    

    public void transaction() {
        // 交易邏輯
        // 輸入帳號密碼
        // 驗證帳號密碼 輸入三次就鎖帳號
        // while loop 讓使用者循環選擇交易項目
        // 1:提領,2:存款,3:餘額查詢,4:結束
        // 提領:防呆 總存款 金額 要大於等於 提領金額
        // 存款:防呆 存款金額要大於0
        int attempts = 0;
        System.out.println("請輸入帳號:");
        String id = scanner.nextLine();
        System.out.println("請輸入密碼:");
        String psw = scanner.nextLine();

        while (attempts < 3 && (!getAccount().equals(id) || !getPassword().equals(psw))) {
             attempts++;
             if (!getAccount().equals(id)) {
                 System.out.print("！沒有此用戶！ ");
             } else {
                 System.out.print("！密碼錯誤！ ");
             }
             System.out.println(">>登入失敗<<,剩餘嘗試次數: " + (3 - attempts));
             if (attempts >= 3) {
                 System.out.println("帳號已鎖定，請聯繫客服");
                 return;
             }
             System.out.println("請重新輸入帳號:");
             id = scanner.nextLine();
             System.out.println("請重新輸入密碼:");
             psw = scanner.nextLine();
        }
        if (getAccount().equals(id) && getPassword().equals(psw) ) {
            System.out.println("登入成功");
                while (true) {
                    System.out.println("請選擇交易項目: 1.提領 2.存款 3.餘額查詢 4.結束");
                    int choice = scanner.nextInt();
                    if (choice == 1) {
                        QuickDeposit();
                       
                    } else if (choice == 2) {
                        System.out.println("請輸入存款金額:");
                        double amount = scanner.nextDouble();
                        if (amount > 0) {
                            setBalance(getBalance() + amount);
                            System.out.println("存款成功，當前餘額: " + getBalance());
                        } else {
                            System.out.println("存款失敗，金額必須大於0");
                        }
                    } else if (choice == 3) {
                        System.out.println("當前餘額: " + getBalance());
                    } else if (choice == 4) {
                        System.out.println("交易結束，謝謝使用");
                        break;
                    } else {
                        System.out.println("無效的選擇，請重新選擇");
                    }
                }
        }
        scanner.close();
    }
}