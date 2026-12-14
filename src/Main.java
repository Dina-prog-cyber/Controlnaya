public class Main {

    public static void main(String[] args) {

        TaskBoard board = new TaskBoard();

        Task t1 = new Task(1, "Изучить Java", "Ivan", 5, false);
        Task t2 = new Task(2, "Написать тесты", "Ivan", 3, false);
        Task t3 = new Task(3, "Исправить баг", "Petr", 4, false);
        Task t4 = new Task(4, "Создать интерфейс", "Anna", 2, true);
        Task t5 = new Task(5, "Проверить код", "Petr", 5, false);
        Task t6 = new Task(6, "Написать документацию", "Anna", 1, false);

        board.add(t1);
        board.add(t2);
        board.add(t3);
        board.add(t4);
        board.add(t5);
        board.add(t6);

        System.out.println("Все задачи:");
        System.out.println(board.getAll());

        System.out.println("\nПоиск задачи с ID 3:");
        System.out.println(board.findById(3));

        System.out.println("\nУдаление задачи с ID 4:");
        System.out.println(board.remove(4));

        System.out.println("\nЗадачи после удаления:");
        System.out.println(board.getAll());

        System.out.println("\nОткрытые задачи Ivan:");
        System.out.println(board.openTitlesFor("Ivan"));

        System.out.println("\nГруппировка задач:");
        System.out.println(board.groupByAssignee());

        try {
            Task invalid = new Task(0, "Тест", "Ivan", 3, false);
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка конструктора: " + e.getMessage());
        }
        try {
            board.add(t1);
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка добавления: " + e.getMessage());
        }
    }
}