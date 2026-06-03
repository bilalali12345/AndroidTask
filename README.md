# Klinq Product Detail App

A modern Android application that displays product details from the [Klinq](https://klinq.com/) API. Built with clean architecture principles, the app features an image pager, color swatch selector, expandable description, quantity control, and a sticky bottom action bar – all matching the provided UI design.

## 📸 Screenshots

<p align="center">
  <img src="screenshots/screen1.png" width="280" alt="Product Detail Screen 1" />
  <img src="screenshots/screen2.png" width="280" alt="Product Detail Screen 2" />
  <img src="screenshots/screen3.png" width="280" alt="Product Detail Screen 3" />
</p>

*(Add your screenshots in the `screenshots/` folder)*

## ✨ Features

- **Product Image Gallery** – Swipeable ViewPager2 with dot indicator
- **Color Swatch Selector** – Horizontal RecyclerView with selection ring and image loading
- **Dynamic Product Info** – Brand, price, SKU, description (HTML rendered)
- **Tabby Payment Integration** – Shows 4 interest-free instalments
- **Quantity Control** – Increase/Decrease with custom buttons
- **Expandable Section** – Product information with toggle arrow
- **Sticky Bottom Actions** – "Add to Bag" and "Share" buttons
- **Edge‑to‑Edge** – Modern display that draws behind system bars
- **Clean MVVM Architecture** – ViewModel, Repository, Retrofit client

## 🛠️ Tech Stack

- **Language:** Kotlin
- **UI:** XML Layouts, ViewBinding, Material Design Components
- **Architecture:** MVVM (ViewModel + LiveData)
- **Networking:** Retrofit2 + Gson
- **Image Loading:** Glide
- **Pager Indicator:** DotsIndicator (ViewPager2)
- **Build System:** Gradle (Kotlin DSL) + Version Catalog (libs.versions.toml)
- **Min SDK:** 29

## 🚀 Getting Started

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or newer
- JDK 11
- Android SDK 29+

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/klinq-product-detail.git
   cd klinq-product-detail
