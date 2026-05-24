package com.day3proj2;

/**
 * Hello world!
 *
 */

import java.util.Scanner;

import com.day3proj2.exceptions.InvalidTitleException;
import com.day3proj2.exceptions.InvalidUserException;
import com.day3proj2.models.Ticket;
import com.day3proj2.models.User;
import com.day3proj2.services.LoggerService;
import com.day3proj2.services.TicketService;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        TicketService service = new TicketService();

        int choice;

        do {

            System.out.println("\n===== Ticketing System =====");
            System.out.println("1. Add Ticket");
            System.out.println("2. List Tickets");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    try {

                        System.out.print("Enter Ticket ID: ");
                        int ticketId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        if (title.trim().isEmpty()) {
                            throw new InvalidTitleException(
                                    "Title cannot be empty.");
                        }

                        System.out.print("Enter Description: ");
                        String description = sc.nextLine();

                        System.out.print("Enter Status: ");
                        String status = sc.nextLine();

                        System.out.print("Enter User ID: ");
                        int userId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter User Name: ");
                        String userName = sc.nextLine();

                        if (userName.trim().isEmpty()) {
                            throw new InvalidUserException(
                                    "User name cannot be empty.");
                        }

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        User user = new User(
                                userId,
                                userName,
                                email);

                        Ticket ticket = new Ticket(
                                ticketId,
                                title,
                                description,
                                status,
                                user);

                        service.addTicket(ticket);

                    } catch (InvalidTitleException | InvalidUserException e) {

                        System.out.println(
                                "Error: " + e.getMessage());

                        LoggerService.logError(
                                e.getMessage());

                    } catch (Exception e) {

                        System.out.println("Invalid input.");

                        LoggerService.logError(
                                e.getMessage());

                        sc.nextLine();
                    }

                    break;

                case 2:

                    service.displayTickets();
                    break;

                case 3:

                    System.out.println("Exiting...");
                    break;

                default:

                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);

        sc.close();
    }
}