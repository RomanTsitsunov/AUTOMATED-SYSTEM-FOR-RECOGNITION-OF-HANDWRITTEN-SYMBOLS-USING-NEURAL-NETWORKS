# Handwritten Character Recognition with Neural Networks

A web application that recognizes Russian and English characters in images, built as a Master's thesis project at Samara National Research University. It compares a **multilayer perceptron (MLP)** with a **convolutional neural network (CNN)** on the same task.

![Java](https://img.shields.io/badge/Java-Spring%20Boot-6DB33F)
![TypeScript](https://img.shields.io/badge/TypeScript-React-3178C6)
![Python](https://img.shields.io/badge/Python-TensorFlow-FF6F00)

## Demo

![Application interface: language selection, image upload and recognized Russian text](docs/app-demo.png)

The user picks a language, uploads an image and gets the recognized text. The interface is in Russian. The example above uses a printed page and shows typical errors: missed or confused characters and lost capitalization.

## Key Results

Character classification accuracy on the test set:

| Alphabet | MLP | CNN | Difference |
|---|---|---|---|
| Russian (33 classes) | 90% | **98%** | +8 pp |
| English (26 classes) | 85% | **94%** | +9 pp |

The CNN outperformed the MLP on both alphabets.

## Features

- Upload an image containing text
- Choose the recognition language (Russian or English)
- Segment the image into lines, words and characters
- Recognize each character with a trained neural network
- View and save the recognized text

## Dataset

The models were trained on [CoMNIST](https://github.com/GregVial/CoMNIST) (Cyrillic-oriented MNIST), a dataset of handwritten Cyrillic and Latin letters:

- 33 Russian and 26 English letter classes
- about 450 images per letter
- 278×278 high-contrast black-and-white PNG files

## Architecture

```mermaid
flowchart LR
    UI["React client<br/>(TypeScript)"] <--> API
    subgraph Server["Spring Boot server (Java)"]
        API[Controller] <--> SVC["Service<br/>preprocessing and segmentation"]
        SVC <--> ML["Python script<br/>trained TensorFlow model"]
    end
```

1. The client sends the image and the selected language to the server.
2. The Java service preprocesses and segments the image.
3. A Python script runs the trained model on the segmented characters.
4. The server assembles the text and returns it to the client.

## Segmentation

The image is split in three steps: **lines → words → characters**. Line detection is based on the number of black pixels in each pixel row.

For character extraction, two algorithms were combined:

| Algorithm | Russian text | English text |
|---|---|---|
| Local minima | 96% | 94% |
| Connected components | 98% | 96% |
| **Combined** | **99%** | **98%** |

These figures measure segmentation only, not end-to-end text recognition.

## Models

Four models were trained: an MLP and a CNN for each alphabet.

### CNN

| Layer | Russian | English |
|---|---|---|
| Convolution + ReLU | 32 filters, 5×5 | 32 filters, 5×5 |
| Max pooling | 3×3 | 2×2 |
| Dropout | 0.3 | 0.2 |
| Convolution + ReLU | 64 filters, 3×3 | 64 filters, 3×3 |
| Max pooling | 2×2 | 2×2 |
| Dropout | 0.3 | 0.2 |
| Dense + ReLU | 256 units | 256 units |
| Dropout | 0.2 | 0.2 |
| Output | Softmax | Softmax |

### MLP

Both MLPs have four hidden layers of 512 neurons with ELU, LeakyReLU, ELU and ELU activations, followed by a Softmax output. The English model also uses Dropout (0.2 after the first hidden layer, 0.3 after the third).

## Experiments

Loss function: categorical cross-entropy. Hyperparameters explored:

- **Optimizer:** Adam, SGD, AdamW, RMSProp
- **Neurons in hidden layers:** 128, 256, 512
- **Epochs:** 10, 20, 40, 60, 80, 100
- **Batch size:** 64, 96, 128

Best configurations (batch size 128 in all cases):

| Model | Optimizer | Neurons | Epochs | Train | Validation | Test | Test loss |
|---|---|---|---|---|---|---|---|
| MLP, Russian | AdamW | 512 | 100 | 94% | 90% | 90% | 0.33 |
| MLP, English | Adam | 512 | 100 | 98% | 87% | 85% | 0.59 |
| CNN, Russian | RMSProp | 256 | 60 | 99% | 98% | 98% | 0.10 |
| CNN, English | Adam | 256 | 80 | 100% | 95% | 94% | 0.28 |

The English CNN shows signs of overfitting: training loss approaches zero while validation loss slowly rises after about 10 epochs.

## Tech Stack

| Part | Technologies |
|---|---|
| Client | TypeScript, React |
| Server | Java, Spring Boot |
| Machine learning | Python, TensorFlow |

## Publication

The results were presented at the 51st Samara Regional Student Scientific Conference, Artificial Intelligence section (Samara, 2025).

## Possible Improvements

- Preserving letter case in the output
- Early stopping and data augmentation to reduce overfitting
- Measuring end-to-end accuracy on full handwritten pages
- Serving the model as a separate service instead of running a script
- Docker setup for cross-platform launch

## Author

**Roman Tsitsunov**, Backend Java Developer

Academic supervisor: Yana V. Solovyeva, PhD (Engineering), Associate Professor, Department of Information Systems and Technologies.
