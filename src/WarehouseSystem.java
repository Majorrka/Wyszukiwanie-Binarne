public class WarehouseSystem {
    public static int findPackageIndex(long[] trackingNumbers, long targetPackage) {
        int left = 0;
        int right = trackingNumbers.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (trackingNumbers[mid] == targetPackage) {
                return mid;
            }

            if (trackingNumbers[mid] < targetPackage) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
    public static int findNextCeilingPackageIndex(long[] trackingNumbers, long targetPackage) {
        int left = 0;
        int right = trackingNumbers.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (trackingNumbers[mid] == targetPackage) {
                return mid;
            }

            if (trackingNumbers[mid] < targetPackage) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        if (left < trackingNumbers.length) {
            return left;
        }

        return -1;
    }

    public static void main(String[] args) {
        long[] warehousePackages = {
                100015L, 100022L, 100038L, 100045L, 100059L,
                100061L, 100074L, 100080L, 100091L, 100099L
        };

        long existingTarget = 100045L;
        int result1 = findPackageIndex(warehousePackages, existingTarget);

        System.out.println("Szukanie istniejącej paczki: " + existingTarget);
        if (result1 != -1) {
            System.out.println("Sukces!!!!! Paczka znajduje się na: " + result1 + " pozycji");
        } else {
            System.out.println("Błąd :( Nie znaleziono paczki w bazie ojojoj.");
        }

        long missing = 100050L;
        int result2 = findPackageIndex(warehousePackages, missing);

        System.out.println("\nSzukanie nieistniejącej paczki: " + missing);
        if (result2 != -1) {
            System.out.println("Sukces! Znaleziono w: " + result2);
        } else {
            System.out.println("Paczki o tym numerze brak w magazynie: " + result2);
        }

        System.out.println("\nSzukanie nieistniejącej paczki v2: " + missing);
        int ceilingResult = findNextCeilingPackageIndex(warehousePackages, missing);

        if (ceilingResult != -1 && warehousePackages[ceilingResult] != missing) {
            System.out.println("Paczki " + missing + " brak w systemie.");
            System.out.println("Najbliższy wyższy oczekujący numer to: "
                    + warehousePackages[ceilingResult] + " (nimerek: " + ceilingResult + ")");
        } else if (ceilingResult != -1) {
            System.out.println("Dokładne indeks: " + ceilingResult);
        } else {
            System.out.println("-> Paczki brak, oraz nie ma w magazynie żadnego wyższego numeru.");
        }
    }
}