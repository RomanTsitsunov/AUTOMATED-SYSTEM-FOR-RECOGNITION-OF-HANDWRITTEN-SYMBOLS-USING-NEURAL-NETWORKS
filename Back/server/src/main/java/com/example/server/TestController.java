package com.example.server;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
public class TestController {
    private Perceptron perceptron;

    @GetMapping("/test")
    public String test() {
        return "test";
    }

    @PostMapping("/addTest")
    public Object addTest(@RequestParam("my_file") MultipartFile file) throws IOException {
        StringBuilder data = new StringBuilder();
        BufferedImage image = ImageIO.read(file.getInputStream());
        BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()));
        while (reader.ready()) {
            data.append(reader.readLine());
        }
        return data.toString();
    }

    @PostMapping("/train")
    public int train(@RequestParam("my_file") MultipartFile file) throws IOException {
        BufferedImage image = ImageIO.read(file.getInputStream());
        BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()));
        reader.readLine();
        ArrayList<double[]> data = new ArrayList<>();
        ArrayList<Byte> target = new ArrayList<>();
        while (reader.ready()) {
            String[] line = reader.readLine().split(",");
            data.add(new double[]{Double.parseDouble(line[0]), Double.parseDouble(line[1])});
            target.add((byte) Double.parseDouble(line[2]));
        }
        double freeWeight = 0;
        double[] weights = new double[]{0, 0};
        double learningRate = 0.005;
        perceptron = new Perceptron(freeWeight, weights, target, learningRate);
        int epochsCount = 100;
        double accuracy = 1e-6;
        return perceptron.fit(data, epochsCount, accuracy);
    }

    @PostMapping("/test")
    public double test(@RequestParam("my_file") MultipartFile file) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()));
        reader.readLine();
        ArrayList<double[]> data = new ArrayList<>();
        ArrayList<Byte> target = new ArrayList<>();
        while (reader.ready()) {
            String[] line = reader.readLine().split(",");
            data.add(new double[]{Double.parseDouble(line[0]), Double.parseDouble(line[1])});
            target.add((byte) Double.parseDouble(line[2]));
        }
        ArrayList<Byte> gettingTarget = perceptron.forwardPass(data);
        System.out.println();
        double loses = perceptron.calcLoss(gettingTarget, target);
        System.out.println(loses);
        return loses;
    }

    @GetMapping("/test1")
    public String test1() {
        return "test1";
    }

    @GetMapping("/test2")
    public String test2() {
        return "test2";
    }

    @GetMapping("/test3")
    public Map test3() {
        return Map.of("data1", "test31", "data2", "test32");
    }
}
