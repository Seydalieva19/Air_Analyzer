public class Main {
    public static void main(String[] args) {

        double[] temperatures = {20.0, 21.5, 24.0, 19.5, 22.0, 25.0, 23.0};
        double  temp = 0;
        int num = temperatures.length;
        double maxtemp = temperatures[0];

        System.out.printf("Temperatures:");
        for(double temperature : temperatures){
            System.out.print(temperature + " ");
            temp+= temperature;

            if(maxtemp < temperature){
                maxtemp = temperature;
            }
        }

        System.out.printf("\nHeftelik orta tempratur: %.2f\n", temp / num);
        System.out.printf("Heftelik en yuksek tempratur:%.2f\n", maxtemp);

    }

}