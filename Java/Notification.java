package myclass;


	abstract class Notification {

	    abstract void sendMessage();
	}

	class EmailNotification extends Notification {

	    @Override
	    void sendMessage() {
	        System.out.println("Email Notification Sent Successfully.");
	    }
	}

	class SMSNotification extends Notification {

	    @Override
	    void sendMessage() {
	        System.out.println("SMS Notification Sent Successfully.");
	    }

	    public static void main(String[] args) {

	        Notification n1 = new EmailNotification();
	        Notification n2 = new SMSNotification();

	        n1.sendMessage();
	        n2.sendMessage();
	    }
	}

