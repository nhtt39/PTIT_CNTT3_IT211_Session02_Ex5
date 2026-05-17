package com.example.session02_it211_bai5.controller;


import com.example.session02_it211_bai5.model.Item;
import com.example.session02_it211_bai5.model.dto.response.ErrorResponse;
import com.example.session02_it211_bai5.service.GenieService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Random;

@RestController
@RequestMapping("/genie")
public class GenieController {

    private final GenieService genieService;

    public GenieController(GenieService genieService) {

        this.genieService = genieService;
    }


    @PostMapping("/create-item")
    public ResponseEntity<?> createItem(@RequestBody Item item) {

        if (!genieService.hasWish()) {

            genieService.addHistory("Hết lượt ước");

            return new ResponseEntity<>(

                    new ErrorResponse("Thần đèn hết lượt"),

                    HttpStatus.FORBIDDEN);
        }


        if (item.getName() == null || item.getName().isEmpty()) {

            return new ResponseEntity<>(

                    new ErrorResponse("Tên không được trống"),

                    HttpStatus.BAD_REQUEST);
        }

        genieService.useWish();

        genieService.addHistory("Tạo item " + item.getName());

        return new ResponseEntity<>(item, HttpStatus.CREATED);
    }


    @PutMapping("/change-status")
    public ResponseEntity<?> changeStatus(@RequestBody Item item) {

        if (!genieService.hasWish()) {

            return new ResponseEntity<>(

                    new ErrorResponse("Thần đèn hết lượt"),

                    HttpStatus.FORBIDDEN);
        }

        genieService.useWish();

        item.setStatus("Đã kích hoạt");

        genieService.addHistory("Đổi trạng thái");

        return ResponseEntity.ok(item);
    }


    @GetMapping("/advice")
    public ResponseEntity<?> advice() {

        if (!genieService.hasWish()) {

            return new ResponseEntity<>(

                    new ErrorResponse("Thần đèn hết lượt"),

                    HttpStatus.FORBIDDEN);
        }

        genieService.useWish();

        String[] data = {

                "Học chăm chỉ",

                "Ngủ đủ giấc",

                "Kiên trì"};

        Random random = new Random();

        String result = data[random.nextInt(data.length)];

        genieService.addHistory("Xin lời khuyên");

        return ResponseEntity.ok(result);
    }


    @GetMapping("/history")
    public Object history() {

        return genieService.getHistory();
    }

}