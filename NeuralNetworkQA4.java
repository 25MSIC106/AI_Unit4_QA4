public class NeuralNetworkQA4 {

    // ReLU Activation
    static double relu(double x) {
        return Math.max(0, x);
    }

    // Sigmoid Activation
    static double sigmoid(double x) {
        return 1 / (1 + Math.exp(-x));
    }

    public static void main(String[] args) {

        // INPUTS
        double x1 = 1;
        double x2 = 2;
        double x3 = 3;

        // WEIGHTS (Example Values)
        double w1=0.5,w2=0.3,w3=0.2;
        double w4=0.4,w5=0.7,w6=0.6;
        double w7=0.8,w8=0.9,w9=0.1;
        double w10=0.2,w11=0.3,w12=0.4;
        double w13=0.5,w14=0.6,w15=0.7;
        double w16=0.8,w17=0.9;

        // ----- HIDDEN LAYER 1 -----
        double a1 = relu(x1*w1 + x2*w2 + x3*w3);
        double a2 = relu(x1*w4 + x2*w5 + x3*w6);
        double a3 = relu(x1*w7 + x2*w8 + x3*w9);

        // ----- HIDDEN LAYER 2 -----
        double a4 = relu(a1*w10 + a2*w11 + a3*w12);
        double a5 = relu(a1*w13 + a2*w14 + a3*w15);

        // ----- OUTPUT LAYER -----
        double output = sigmoid(a4*w16 + a5*w17);

        // PRINT
        System.out.println("a1: " + a1);
        System.out.println("a2: " + a2);
        System.out.println("a3: " + a3);
        System.out.println("a4: " + a4);
        System.out.println("a5: " + a5);
        System.out.println("Final Output: " + output);
    }
}
