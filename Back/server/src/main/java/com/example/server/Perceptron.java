package com.example.server;

import java.util.ArrayList;

public class Perceptron {
    private double freeWeight;
    private double[] weights;
    private ArrayList<Byte> factTarget;
    private double learningRate;

    public Perceptron(double freeWeight, double[] weights, ArrayList<Byte> target, double learningRate) {
        this.freeWeight = freeWeight;
        this.weights = weights;
        this.factTarget = target;
        this.learningRate = learningRate;
    }

    public ArrayList<Byte> forwardPass(ArrayList<double[]> data) {
        ArrayList<Byte> gettingTarget = new ArrayList<>();
        for (double[] props: data) {
            double weight = freeWeight;
            for (int i = 0; i < props.length; i++) {
                weight += props[i] * weights[i];
            }
            gettingTarget.add(signedActivationFunc(weight));
        }
        return gettingTarget;
    }

    private void backwardPass(ArrayList<double[]> data, ArrayList<Byte> gettingTarget) {
        double[] diffWeights = new double[]{0, 0};
        double diffFreeWeight = 0;
        int n = gettingTarget.size();
        for (int i = 0; i < n; i++) {
            byte loss = (byte) (gettingTarget.get(i) - factTarget.get(i));
            diffFreeWeight += loss;
            diffWeights[0] += data.get(i)[0] * (loss);
            diffWeights[1] += data.get(i)[1] * (loss);
        }
        diffFreeWeight /= (n * 1.0);
        diffWeights[0] /= (n * 1.0);
        diffWeights[1] /= (n * 1.0);
        this.freeWeight -= learningRate * diffFreeWeight;
        this.weights[0] -= learningRate * diffWeights[0];
        this.weights[1] -= learningRate * diffWeights[1];
    }

    private byte signedActivationFunc(double weight) {
        return (byte) (weight > 0 ? 1: 0);
    }

    public double calcLoss(ArrayList<Byte> gettingTarget, ArrayList<Byte> factTarget) {
        double loss = 0;
        int n = gettingTarget.size();
        for (int i = 0; i < n; i++) {
            loss += (gettingTarget.get(i) - factTarget.get(i)) * (gettingTarget.get(i) - factTarget.get(i));
        }
        return loss / (2 * n);
    }

    public int fit(ArrayList<double[]> data, int epochsCount, double accuracy) {
        for (int epoch = 1; epoch <= epochsCount; epoch++) {
            ArrayList<Byte> gettingTarget = forwardPass(data);
            double loss = calcLoss(gettingTarget, factTarget);
            System.out.println(loss);
            if (loss <= accuracy) {
                System.out.println("epochs: " + epoch);
                return epoch;
            }
            backwardPass(data, gettingTarget);
        }
        return 0;
    }

    public void setWeights(double freeWeight, double[] weights) {
        this.freeWeight = freeWeight;
        this.weights = weights;
    }

    public void setFactTarget(ArrayList<Byte> target) {
        this.factTarget = target;
    }

    public void setLearningRate(double learningRate) {
        this.learningRate = learningRate;
    }
}
