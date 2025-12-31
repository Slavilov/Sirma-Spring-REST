package com.example.santaworkshop.config;

import com.example.santaworkshop.dto.gift.CreateGiftRequest;
import com.example.santaworkshop.dto.elf.CreateElfRequest;
import com.example.santaworkshop.model.ElfSkillLevel;
import com.example.santaworkshop.model.GiftCategory;
import com.example.santaworkshop.model.GiftStatus;
import com.example.santaworkshop.service.ElfService;
import com.example.santaworkshop.service.GiftService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seed(GiftService giftService, ElfService elfService) {
        return args -> {
            giftService.create(new CreateGiftRequest("Teddy Bear", GiftCategory.TOY, 5, false, GiftStatus.READY));
            giftService.create(new CreateGiftRequest("Harry Potter", GiftCategory.BOOK, 11, true, GiftStatus.READY));
            giftService.create(new CreateGiftRequest("Smart Watch", GiftCategory.GADGET, 16, false, GiftStatus.PENDING));

            elfService.create(new CreateElfRequest("Buddy", ElfSkillLevel.SENIOR));
            elfService.create(new CreateElfRequest("Jovie", ElfSkillLevel.MID));
        };
    }
}
