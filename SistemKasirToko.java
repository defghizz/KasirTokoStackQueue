import java.util.Scanner;

public class SistemKasirToko {

// Node
    static class Node {
        String nomorAntrian;
        String namaPelanggan;
        double totalBelanja;
        Node next;

        Node(String nomorAntrian, String namaPelanggan, double totalBelanja) {
            this.nomorAntrian  = nomorAntrian;
            this.namaPelanggan = namaPelanggan;
            this.totalBelanja  = totalBelanja;
            this.next          = null;
        }
    }

    // Queue
    static class Queue {
        Node head; // front of queue
        Node tail; // rear of queue
        int size;

        Queue() {
            head = tail = null;
            size = 0;
        }

        // Enqueue
        void enqueue(String nomorAntrian, String namaPelanggan, double totalBelanja) {
            Node newNode = new Node(nomorAntrian, namaPelanggan, totalBelanja);
            if (tail == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
            size++;
            System.out.println("Data pelanggan ditambahkan ke antrian!");
        }

        // Dequeue — remove from head, return node
        Node dequeue() {
            if (head == null) return null;

            if (size < 5) {
                System.out.println("Antrian belum cukup! Minimal 5 pelanggan dalam antrian.");
                return null;
            }

            Node served = head;
            head = head.next;
            if (head == null) tail = null;
            size--;
            return served;
        }

        boolean isEmpty() {
            return head == null;
        }

        void tampilkanAntrian() {
            if (isEmpty()) {
                System.out.println("Antrian kosong.");
                return;
            }
            System.out.println("Antrian Saat Ini:");
            Node current = head;
            int urutan = 1;
            while (current != null) {
                System.out.printf("%d. [%s] %s - Rp%.0f%n",
                        urutan++,
                        current.nomorAntrian,
                        current.namaPelanggan,
                        current.totalBelanja);
                current = current.next;
            }
            System.out.println("Total antrian: " + size);
        }
    }

    // Stack
    static class Stack {
        Node top;
        int size;

        Stack() {
            top  = null;
            size = 0;
        }

        // Push
        void push(String nomorAntrian, String namaPelanggan, double totalBelanja) {
            Node newNode = new Node(nomorAntrian, namaPelanggan, totalBelanja);
            newNode.next = top;
            top = newNode;
            size++;
        }

        boolean isEmpty() {
            return top == null;
        }

        void tampilkanRiwayat() {
            if (isEmpty()) {
                System.out.println("Belum ada riwayat transaksi.");
                return;
            }
            System.out.println("Riwayat Transaksi (Terbaru -> Lama):");
            Node current = top;
            int urutan = 1;
            while (current != null) {
                System.out.printf("%d. [%s] %s - Rp%.0f%n",
                        urutan++,
                        current.nomorAntrian,
                        current.namaPelanggan,
                        current.totalBelanja);
                current = current.next;
            }
            System.out.println("Total transaksi: " + size);
        }
    }

    // Main
    public static void main(String[] args) {
        Scanner sc      = new Scanner(System.in);
        Queue antrian   = new Queue();
        Stack riwayat   = new Stack();
        int pilihan;

        do {
            System.out.println("\n=== SISTEM KASIR TOKO ===");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Layani Pelanggan");
            System.out.println("3. Tampilkan Antrian");
            System.out.println("4. Lihat Riwayat Transaksi");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine();
            System.out.println();

            switch (pilihan) {
                case 1: // Enqueue
                    System.out.print("Masukkan Nomor Antrian: ");
                    String nomor = sc.nextLine();
                    System.out.print("Masukkan Nama Pelanggan: ");
                    String nama = sc.nextLine();
                    System.out.print("Masukkan Total Belanja: ");
                    double belanja = sc.nextDouble();
                    sc.nextLine();
                    antrian.enqueue(nomor, nama, belanja);
                    break;

                case 2: // Dequeue + Push to Stack
                    if (antrian.isEmpty()) {
                        System.out.println("Antrian kosong, tidak ada pelanggan yang dilayani.");
                        break;
                    }
                    Node served = antrian.dequeue();
                    if (served != null) {
                        System.out.println("Melayani pelanggan " + served.nomorAntrian +
                                           " (" + served.namaPelanggan + ")");
                        riwayat.push(served.nomorAntrian, served.namaPelanggan, served.totalBelanja);
                        System.out.println("Transaksi disimpan ke riwayat.");
                    }
                    break;

                case 3: // Tampilkan antrian
                    antrian.tampilkanAntrian();
                    break;

                case 4: // Cek riwayat transaksi
                    riwayat.tampilkanRiwayat();
                    break;

                case 5:
                    System.out.println("Terima kasih! Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 5);

        sc.close();
    }
}