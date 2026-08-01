package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static MovieManager<Movie> movieManager = new MovieManager<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("-----------Chọn chức năng-----------");
            System.out.println("1. Thêm phim");
            System.out.println("2. Xóa phim");
            System.out.println("3. Sửa phim");
            System.out.println("4. Hiển thị phim");
            System.out.println("5. Tìm kiếm phim theo tên");
            System.out.println("6. Lọc phim theo rating");
            System.out.println("7. Thoát");
            System.out.print("Nhập chức năng: ");
            try {
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        addMovie(scanner);
                        break;
                    case 2:
                        removeMovie(scanner);
                        break;
                    case 3:
                        updateMovie(scanner);
                        break;
                    case 4:
                        movieManager.printAllMovies();
                        break;
                    case 5:
                        findMovieByName(scanner);
                        break;
                    case 6:
                        filterMoviesByRating(scanner);
                        break;
                    case 7:
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Vui lòng nhập 1-7");
                }
            } catch (Exception e) {
                System.out.println("Vui lòng nhập 1-7");
                scanner.nextLine();
            }
        }
    }

    public static void addMovie(Scanner scanner) {
        System.out.print("Nhập ID phim: ");
        String id = scanner.next();
        System.out.print("Nhập tên phim: ");
        String title = scanner.next();
        System.out.print("Nhập tên đạo diễn: ");
        String director = scanner.next();
        System.out.print("Nhập ngày phát hành (dd-MM-yyyy): ");
        String releaseDate = scanner.next();
        double rating;
        do {
            System.out.print("Nhập rating phim: ");
            scanner.nextLine();
            String ratingInput = scanner.nextLine();
            try {
                rating = Double.parseDouble(ratingInput);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Nhập sai định dạng rating");
            }
        } while (true);
        Movie movie = new Movie(id, title, director, releaseDate, rating);
        movieManager.addMovie(movie);
    }

    public static void removeMovie(Scanner scanner) {
        System.out.print("Nhập ID phim cần xóa: ");
        String id = scanner.next();
        movieManager.removeMovie(id);
    }

    public static void updateMovie(Scanner scanner) {
        System.out.print("Nhập ID phim cần sửa: ");
        String id = scanner.next();
        System.out.print("Nhập tên phim mới: ");
        String title = scanner.next();
        System.out.print("Nhập tên đạo diễn mới: ");
        String director = scanner.next();
        System.out.print("Nhập ngày phát hành mới: ");
        String releaseDate = scanner.next();
        double rating;
        do {
            System.out.print("Nhập rating phim mới: ");
            String ratingInput = scanner.nextLine();
            try {
                rating = Double.parseDouble(ratingInput);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Nhập sai định dạng rating");
            }
        } while (true);
        Movie movie = new Movie(id, title, director, releaseDate, rating);
        movieManager.updateMovie(id, movie);
    }

    public static void findMovieByName(Scanner scanner) {
        System.out.print("Nhập tên phim cần tìm: ");
        String name = scanner.nextLine();
        Movie movie = movieManager.getMovieByName(name);
        if (movie != null) {
            System.out.println(movie);
        } else {
            System.out.println("Không tìm thấy phim");
        }
    }

    public static void filterMoviesByRating(Scanner scanner) {
        double rating = 8;
        ArrayList<Movie> movies = movieManager.getMovieByRating(rating);
        if (movies != null) {
            for (Movie movie : movies) {
                System.out.println(movie);
            }
        } else {
            System.out.println("Không tìm thấy phim");
        }
    }

    public static void printAllMovies() {
        movieManager.printAllMovies();
    }

}