package lab3;

public class Savings {
	//Gishuun ugugdluud
	private String name ;
    private String currency;
    private double annualRate;
    private int months;
    private double initialBalance;
    //Baiguulagch metod
    public Savings(String name, String currency, double annualRate, int months, double initialBalance) {
    	 this.name = name;
         this.currency = currency;
         this.annualRate = annualRate;
         this.months = months;
         this.initialBalance = initialBalance ;
		}
    // HUrimtlagdsan huu oloh private metod
    private double savingscalcaccrued() {
        return (initialBalance * (annualRate / 12) * months) / 100;
    }

    // Hadgalamjiin etssiin uldegdel tootsooloh private metod
    private double savingscalc() {
        return initialBalance + savingscalcaccrued();
    }

    // Ur dung hevleh public metod
   
    public void savingsreport() {
        System.out.println("------ ХАДГАЛАМЖИЙН ТАЙЛАН ------");
        System.out.printf("Хадгаламжийн нэр: %s\n", name);
        System.out.printf("Валют:           %s\n", currency);
        System.out.printf("Жилийн хүү:      %.2f%%\n", annualRate);
        System.out.printf("Хугацаа:         %d сар\n", months);
        System.out.printf("Эхний үлдэгдэл:   %,.2f %s\n", initialBalance, currency);
        System.out.println("---------------------------------");
        System.out.printf("Хуримтлагдсан хүү: %,.2f %s\n", savingscalcaccrued(), currency);
        System.out.printf("Эцсийн үлдэгдэл:   %,.2f %s\n", savingscalc(), currency);
        System.out.println("---------------------------------");
    }
}
  