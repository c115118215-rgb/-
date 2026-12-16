package mis.mavenproject1;

public class Temperature {
    private double celsius;

    public void setCelsius(double c) {
        this.celsius = c;
    }

    public double toFahrenheit() {
        return celsius * 9.0 / 5.0 + 32.0;
    }

    public String suggest() {
        if (celsius < 15.0) {
            return "冷";
        } else if (celsius <= 27.0) {
            return "舒適";
        } else {
            return "熱";
        }
    }

    // 測試用：先執行這個檔案的 Run File，確認輸出是否符合檢查數字
    public static void main(String[] args) {
        Temperature t = new Temperature();

        t.setCelsius(25);
        System.out.println(t.toFahrenheit() + " °F，" + t.suggest());

        t.setCelsius(35);
        System.out.println(t.toFahrenheit() + " °F，" + t.suggest());
    }
}