package com.example.demo.config;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(ProductRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.saveAll(List.of(
                        // === ELECTRONICS (20) ===
                        new Product(null, "AirPods Pro Max", "Electronics", 549.0, 4.9, "🎧"),
                        new Product(null, "Samsung QLED 4K TV", "Electronics", 3499.0, 4.9, "📺"),
                        new Product(null, "iPhone 15 Pro Max", "Electronics", 1599.0, 4.9, "📱"),
                        new Product(null, "MacBook Pro 16-inch", "Electronics", 2499.0, 4.8, "💻"),
                        new Product(null, "Sony PlayStation 5", "Electronics", 499.0, 4.9, "🎮"),
                        new Product(null, "Dell XPS 15", "Electronics", 1899.0, 4.7, "💻"),
                        new Product(null, "Apple Watch Ultra", "Electronics", 799.0, 4.8, "⌚"),
                        new Product(null, "Bose QuietComfort", "Electronics", 329.0, 4.7, "🎧"),
                        new Product(null, "iPad Pro 12.9\"", "Electronics", 1099.0, 4.9, "📱"),
                        new Product(null, "Nintendo Switch OLED", "Electronics", 349.0, 4.8, "🎮"),
                        new Product(null, "Logitech MX Master 3", "Electronics", 99.0, 4.8, "🖱️"),
                        new Product(null, "Sony WH-1000XM5", "Electronics", 398.0, 4.9, "🎧"),
                        new Product(null, "Keychron K2 Keyboard", "Electronics", 79.0, 4.7, "⌨️"),
                        new Product(null, "GoPro HERO11 Black", "Electronics", 399.0, 4.6, "📷"),
                        new Product(null, "Samsung Galaxy S23 Ultra", "Electronics", 1199.0, 4.8, "📱"),
                        new Product(null, "LG UltraGear 27\" Monitor", "Electronics", 349.0, 4.7, "🖥️"),
                        new Product(null, "Amazon Echo Dot", "Electronics", 49.0, 4.5, "🔊"),
                        new Product(null, "Garmin Fenix 7", "Electronics", 699.0, 4.8, "⌚"),
                        new Product(null, "DJI Mini 3 Pro Drone", "Electronics", 759.0, 4.9, "🚁"),
                        new Product(null, "Razer DeathAdder Mouse", "Electronics", 69.0, 4.6, "🖱️"),

                        // === CLOTHING (20) ===
                        new Product(null, "Cashmere Sweater", "Clothing", 299.0, 4.7, "🧥"),
                        new Product(null, "Levi's 501 Original", "Clothing", 129.0, 4.6, "👖"),
                        new Product(null, "Moncler Puffer Jacket", "Clothing", 1499.0, 4.9, "❄️"),
                        new Product(null, "Nike Air Force 1", "Clothing", 110.0, 4.8, "👟"),
                        new Product(null, "Silk Evening Gown", "Clothing", 450.0, 4.7, "👗"),
                        new Product(null, "Burberry Trench Coat", "Clothing", 1890.0, 4.8, "🧥"),
                        new Product(null, "Merino Wool Socks", "Clothing", 25.0, 4.9, "🧦"),
                        new Product(null, "Ray-Ban Aviators", "Clothing", 160.0, 4.7, "🕶️"),
                        new Product(null, "Gucci Leather Belt", "Clothing", 450.0, 4.8, "🎀"),
                        new Product(null, "Adidas Ultraboost", "Clothing", 190.0, 4.8, "👟"),
                        new Product(null, "Patagonia Fleece Zip", "Clothing", 139.0, 4.8, "🧥"),
                        new Product(null, "The North Face Parka", "Clothing", 350.0, 4.7, "❄️"),
                        new Product(null, "Lululemon Align Leggings", "Clothing", 98.0, 4.9, "👖"),
                        new Product(null, "Ralph Lauren Polo Shirt", "Clothing", 95.0, 4.6, "👕"),
                        new Product(null, "Zara Wool Overcoat", "Clothing", 149.0, 4.4, "🧥"),
                        new Product(null, "Vans Old Skool", "Clothing", 70.0, 4.7, "🛹"),
                        new Product(null, "Tom Ford Sunglasses", "Clothing", 395.0, 4.8, "🕶️"),
                        new Product(null, "Columbia Rain Jacket", "Clothing", 90.0, 4.5, "☔"),
                        new Product(null, "Champion Reverse Weave Hoodie", "Clothing", 65.0, 4.8, "🧥"),
                        new Product(null, "Timberland Premium Boots", "Clothing", 198.0, 4.7, "🥾"),

                        // === BOOKS (20) ===
                        new Product(null, "Clean Code", "Books", 59.0, 4.8, "📖"),
                        new Product(null, "System Design Interview", "Books", 49.0, 4.7, "📐"),
                        new Product(null, "Atomic Habits", "Books", 24.0, 4.9, "📚"),
                        new Product(null, "The Pragmatic Programmer", "Books", 55.0, 4.8, "📘"),
                        new Product(null, "Dune by Frank Herbert", "Books", 18.0, 4.7, "🏜️"),
                        new Product(null, "1984 by George Orwell", "Books", 15.0, 4.8, "👁️"),
                        new Product(null, "Thinking, Fast and Slow", "Books", 22.0, 4.6, "🧠"),
                        new Product(null, "Sapiens", "Books", 25.0, 4.8, "🌍"),
                        new Product(null, "Intro to Algorithms", "Books", 85.0, 4.7, "💻"),
                        new Product(null, "Design Patterns (GoF)", "Books", 65.0, 4.8, "🏗️"),
                        new Product(null, "Designing Data-Intensive Apps", "Books", 50.0, 4.9, "🗄️"),
                        new Product(null, "Cracking the Coding Interview", "Books", 39.0, 4.7, "💼"),
                        new Product(null, "Clean Architecture", "Books", 45.0, 4.8, "🏛️"),
                        new Product(null, "Deep Work", "Books", 20.0, 4.7, "🎯"),
                        new Product(null, "The Alchemist", "Books", 16.0, 4.8, "✨"),
                        new Product(null, "Rich Dad Poor Dad", "Books", 18.0, 4.7, "💰"),
                        new Product(null, "Man's Search for Meaning", "Books", 14.0, 4.9, "🕊️"),
                        new Product(null, "The Hobbit", "Books", 15.0, 4.8, "🐉"),
                        new Product(null, "Harry Potter Sorcerer's Stone", "Books", 12.0, 4.8, "🧙‍♂️"),
                        new Product(null, "Lord of the Rings Box Set", "Books", 75.0, 4.9, "💍"),

                        // === HOME & GARDEN (20) ===
                        new Product(null, "Marble Coffee Table", "Home", 899.0, 4.8, "☕"),
                        new Product(null, "Italian Leather Sofa", "Home", 4999.0, 4.9, "🛋️"),
                        new Product(null, "Dyson V15 Vacuum", "Home", 749.0, 4.8, "🧹"),
                        new Product(null, "Philips Hue Starter Kit", "Home", 199.0, 4.7, "💡"),
                        new Product(null, "Nespresso Vertuo", "Home", 180.0, 4.6, "☕"),
                        new Product(null, "Persian Area Rug", "Home", 1200.0, 4.9, "🧶"),
                        new Product(null, "Memory Foam Mattress", "Home", 850.0, 4.7, "🛏️"),
                        new Product(null, "Cast Iron Skillet", "Home", 50.0, 4.8, "🍳"),
                        new Product(null, "Ceramic Plant Pot", "Home", 35.0, 4.5, "🪴"),
                        new Product(null, "Vitamix Blender", "Home", 450.0, 4.9, "🍹"),
                        new Product(null, "KitchenAid Stand Mixer", "Home", 399.0, 4.9, "🧁"),
                        new Product(null, "iRobot Roomba j7+", "Home", 799.0, 4.7, "🤖"),
                        new Product(null, "Le Creuset Dutch Oven", "Home", 350.0, 4.9, "🍲"),
                        new Product(null, "Weber Spirit Gas Grill", "Home", 499.0, 4.7, "🍔"),
                        new Product(null, "Herman Miller Aeron Chair", "Home", 1200.0, 4.8, "🪑"),
                        new Product(null, "Ninja Air Fryer", "Home", 120.0, 4.8, "🍟"),
                        new Product(null, "Yeti Tundra Cooler", "Home", 275.0, 4.8, "🧊"),
                        new Product(null, "Casper Original Pillows (Set of 2)", "Home", 130.0, 4.6, "🛌"),
                        new Product(null, "Bamboo Bed Sheets", "Home", 85.0, 4.7, "🛏️"),
                        new Product(null, "Indoor Bonsai Tree", "Home", 45.0, 4.5, "🌳")
                ));
                System.out.println("Database seeded with 80 mock products!");
            }
        };
    }
}