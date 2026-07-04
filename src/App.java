

public class App {
    public static void main(String[] args) throws Exception {
        
        int[] numbers; //Declaring an array but not taking space
        numbers = new int[5]; // initializing an array
        
        int[] numbers2 = {1, 2, 3, 4, 5, 7, 8, 9, 20, 22}; 
        //numbers2[0] = 420;

        //int firstNumber = numbers2[0];

        for (int i = 0; i < numbers2.length; i++) {
            //numbers2[i] = numbers2[i]*2;
            System.out.println("Primeiro for: " + numbers2[i]);
        }

        //Forma simplificada de fazer a mesma coisa "int number : numbers2"
        for (int number : numbers2) {
            System.out.println("Segundo for: " + number);
        }

        String[] friends = {"Douglinhas", "Luan", "Lana", "André", "Carol", "Nando"};

        for (String friend : friends) {
            System.out.println("Welcome to my party: " + friend);
        }
        
        




    }
}
