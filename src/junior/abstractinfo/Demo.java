package junior.abstractinfo;

public class Demo {
    public static void main(String[] args) {
        Notification email = new EmailNotification("aa@gmail.com");
        email.send();
        email.log();

        Notification sms = new SmsNotification("0911222333");
        sms.send();
        sms.log();
    }
    
    }

