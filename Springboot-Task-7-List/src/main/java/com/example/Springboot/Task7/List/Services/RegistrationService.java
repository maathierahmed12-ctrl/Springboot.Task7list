package com.example.Springboot.Task7.List.Services;

import com.example.Springboot.Task7.List.Entities.EventRegistration;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;

@Service

public class RegistrationService {


        private Map<Integer, EventRegistration> registrations = new HashMap<>();

        public RegistrationService() {
            registrations.put(101, new EventRegistration(101, "Ahmed"));
            registrations.put(102, new EventRegistration(102, "Sara"));
            registrations.put(103, new EventRegistration(103, "John"));
        }

        public String deleteMultipleByIds(List<Integer> ids) {

            List<Integer> deletedIds = new ArrayList<>();
            List<Integer> notFoundIds = new ArrayList<>();

            for (Integer id : ids) {

                if (registrations.containsKey(id)) {
                    registrations.remove(id);
                    deletedIds.add(id);
                } else {
                    notFoundIds.add(id);
                }
            }

            return "Bulk Deletion Completed"
                    + "Total Requested: " + ids.size() + "..."
                    + "Deleted Successfully: " + deletedIds.size() + "..."
                    + "Deleted IDs: " + deletedIds + "..."
                    + "Not Found IDs: " + notFoundIds;
        }

    @RestController
    @RequestMapping("/registrations")

    public static class RegistrationController {

        private final RegistrationService service;

        public RegistrationController(RegistrationService service) {
            this.service = service;
        }

        @DeleteMapping
        public String deleteBulk(@RequestParam String ids) {

            List<Integer> idList = Arrays.stream(ids.split(","))
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());

            return service.deleteMultipleByIds(idList);
        }
    }
    }

