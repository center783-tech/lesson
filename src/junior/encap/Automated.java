package junior.encap;

public class Automated {
    private String acount;
    private String password;
    private double balance;

    public String getAcount() {
        return this.acount;
    }

    public void setAcount(String acount) {
        this.acount = acount;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public double Balance() {
        return this.balance;
    }

    public void Balance(double balance) {
        this.balance = balance;
    }
}
        // 封裝的課後練習
        // 1. 冷氣機的控制 AirConditioner
        // 屬性: temperature(int)
        // 設定溫度防呆: 溫度要在16-30度之間
        // 要有設定溫度的方法, 還要取得溫度的方法
        // 2. Netflix的會員系統 NetflixMember
        // 屬性: name(String), vip(boolean)
        // 初始化就設定好會員名稱name, vip是false
        // 方法是升級會員 upgradeToVip()
        // watchMovie() 方法裡面要判斷如果是vip會員就可以看電影, 不是vip會員就不能看電影, 要升級會員才能看電影