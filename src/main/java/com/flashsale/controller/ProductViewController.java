package com.flashsale.controller;

import com.flashsale.model.FlashSaleProduct;
import com.flashsale.service.FlashSaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Map;

@Controller
public class ProductViewController {

    @Autowired
    private FlashSaleService flashSaleService;

    // This map stores the product details I found for you
    private static final Map<Integer, List<String>> PRODUCT_DETAILS = Map.ofEntries(
        Map.entry(1, List.of("Processor: Intel® Core™ i7-13700HX", "Graphics: NVIDIA® GeForce RTX™ 4070", "Display: 16.1\" QHD (2560 x 1440), 240 Hz", "Memory: 32GB DDR5 RAM", "Cooling: OMEN Tempest Cooling")),
        Map.entry(2, List.of("Processor: 13th Gen Intel® Core™ i5-13450HX", "Graphics: NVIDIA® GeForce RTX™ 3050, 6 GB", "Display: 15.6\" FHD 120Hz", "Memory: 16 GB DDR5", "Features: Alienware-inspired thermal design")),
        Map.entry(3, List.of("Processor: Intel® Core™ i7-9750H", "Graphics: NVIDIA® GeForce® GTX 1050", "Display: 15.6\" Full-HD IPS 120 Hz", "Memory: 8 GB DDR4 RAM", "Storage: 512 GB PCIe SSD")),
        Map.entry(4, List.of("Chip: Apple M3 (8-core CPU, 10-core GPU)", "Display: 13.6-inch Liquid Retina", "Memory: 8GB unified RAM", "Storage: 512GB SSD", "Features: 1080p FaceTime HD camera, Touch ID")),
        Map.entry(5, List.of("Processor: Intel® Core™ i5-12450HX", "Graphics: NVIDIA® GeForce RTX™ 3050 6GB", "Display: 15.6\" FHD (1920 x 1080), 144Hz", "Memory: 16 GB DDR5-4800MT/s", "AI: Lenovo AI Engine+")),
        Map.entry(6, List.of("Camera: 200MP Ultra-High Res", "Processor: MediaTek Dimensity 7200-Ultra", "Display: 6.67\" 3D Curved AMOLED, 120Hz", "Battery: 120W HyperCharge, 5000mAh", "IP Rating: IP68 Water Resistance")),
        Map.entry(7, List.of("Processor: Snapdragon 8 Gen 3", "Camera: 50MP (wide) + 50MP (telephoto)", "Display: 6.78-inch LTPO AMOLED, 144Hz", "Battery: 5400 mAh, 100W Fast Charging", "RAM: 16GB")),
        Map.entry(8, List.of("Camera: 200MP Wide + 50MP (5x Optic Zoom)", "Processor: Snapdragon 8 Gen 3 for Galaxy", "Display: 6.8\" QHD+ Dynamic AMOLED 2X", "Features: Built-in S Pen, Galaxy AI", "Battery: 5,000mAh")),
        Map.entry(9, List.of("Chip: A17 Pro (6-core CPU, 6-core GPU)", "Camera: 48MP Main + 12MP 5x Telephoto", "Display: 6.7\" Super Retina XDR, ProMotion", "Material: Titanium design", "Port: USB-C (USB 3)")),
        Map.entry(10, List.of("Sensor: HERO 25K, 16,000 DPI", "Buttons: 11 programmable", "Features: Tunable weight system (5x 3.6g)", "Scroll: Dual-mode hyper-fast", "Lighting: LIGHTSYNC RGB")),
        Map.entry(11, List.of("Sensor: Optical tracking, 1000 DPI", "Connectivity: 2.4 GHz (10m range)", "Battery: 12-month battery life (1 AA)", "Design: Ambidextrous, compact", "Plug & Play: Yes")),
        Map.entry(12, List.of("Design: Clearview Transparent Body", "Connectivity: Triple-Mode (BT 5.0, 2.4Ghz)", "Features: Silent Click Technology", "Scroll Wheel: Metal", "Battery: USB-C Charging"))
    );

    @GetMapping("/products/{fspId}")
    public String getProductDetailsPage(@PathVariable int fspId, Model model) {

        // 1. Get the flash sale product (for price, stock, and product info)
        FlashSaleProduct fsp = flashSaleService.getFlashSaleProductById(fspId);

        // 2. Get the Google-sourced details using the *original* product ID
        int originalProductId = fsp.getProduct().getProductId();
        List<String> details = PRODUCT_DETAILS.get(originalProductId);

        // 3. Send all data to the page
        model.addAttribute("fsp", fsp);
        model.addAttribute("details", details);

        return "product-detail";
    }
}