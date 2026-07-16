package junior.practice;

public class NetflixMember {
    private String name;
    private boolean vip;

    public NetflixMember(String name) {
        setName(name);
        setVip(false);
    }

    public void upVip() {
        setVip(true);
        this.vip = true;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    public void watchMovie() {
        if (this.vip) {
            System.out.println(this.name + " 是 VIP 會員，可以觀看電影。");
        } else {
            System.out.println(this.name + " 不是 VIP 會員，無法觀看電影。");
        }
    }
}
