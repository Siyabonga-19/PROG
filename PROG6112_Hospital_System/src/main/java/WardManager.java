import java.util.*;

public class WardManager {
    private final List<Patient> patients = new ArrayList<>();
    private final String[][] bedLayout = new String[4][5];
    private final String wardNumber = "W1";

    public WardManager() {
        initializeBeds();
    }

    private void initializeBeds() {
        int bedCount = 1;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                bedLayout[i][j] = String.format("B%02d", bedCount++);
            }
        }
    }

    public List<Patient> getPatients() { return patients; }

    public boolean registerPatient(Patient patient) {
        if (findPatientById(patient.getPatientId()) != null) {
            return false;
        }
        return patients.add(patient);
    }

    public Patient findPatientById(String patientId) {
        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(patientId)) {
                return p;
            }
        }
        return null;
    }

    public boolean updatePatient(String patientId, String firstName, String lastName, int age, String gender, String condition) {
        Patient p = findPatientById(patientId);
        if (p != null) {
            p.setFirstName(firstName);
            p.setLastName(lastName);
            p.setAge(age);
            p.setGender(gender);
            p.setMedicalCondition(condition);
            return true;
        }
        return false;
    }

    public boolean deletePatient(String patientId) {
        Patient p = findPatientById(patientId);
        if (p != null) {
            if (p instanceof Inpatient) {
                releaseBed(((Inpatient) p).getBedNumber());
            }
            return patients.remove(p);
        }
        return false;
    }

    public boolean allocateBed(String patientId, String bedCode) {
        Patient p = findPatientById(patientId);
        if (p == null || !(p instanceof Inpatient)) {
            return false;
        }

        Inpatient inp = (Inpatient) p;
        if (inp.getBedNumber() != null && !inp.getBedNumber().isEmpty()) {
            return false;
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (bedLayout[i][j].equalsIgnoreCase(bedCode)) {
                    bedLayout[i][j] = "OCC";
                    inp.setWardNumber(wardNumber);
                    inp.setBedNumber(bedCode.toUpperCase());
                    return true;
                }
            }
        }
        return false;
    }

    public boolean releaseBed(String bedCode) {
        if (bedCode == null) {
            return false;
        }
        
        int bedNum;
        try {
            bedNum = Integer.parseInt(bedCode.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException e) {
            return false;
        }

        if (bedNum < 1 || bedNum > 20) return false;

        int row = (bedNum - 1) / 5;
        int col = (bedNum - 1) % 5;
        String originalCode = String.format("B%02d", bedNum);

        if (bedLayout[row][col].equals("OCC")) {
            bedLayout[row][col] = originalCode;
            for (Patient p : patients) {
                if (p instanceof Inpatient) {
                    Inpatient inp = (Inpatient) p;
                    if (originalCode.equalsIgnoreCase(inp.getBedNumber())) {
                        inp.setBedNumber(null);
                        inp.setWardNumber(null);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public List<String> getAvailableBeds() {
        List<String> available = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (!bedLayout[i][j].equals("OCC")) {
                    available.add(bedLayout[i][j]);
                }
            }
        }
        return available;
    }

    public List<String> getOccupiedBeds() {
        List<String> occupied = new ArrayList<>();
        int bedCount = 1;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (bedLayout[i][j].equals("OCC")) {
                    occupied.add(String.format("B%02d", bedCount));
                }
                bedCount++;
            }
        }
        return occupied;
    }

    public void displayWardLayout() {
        System.out.println("\n--- Current Ward Layout (4x5) ---");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.printf("[ %-3s ] ", bedLayout[i][j]);
            }
            System.out.println();
        }
    }

    public double getOccupancyPercentage() {
        return (getOccupiedBeds().size() / 20.0) * 100.0;
    }

    public void sortPatientsByLastName() {
        patients.sort(Comparator.comparing(Patient::getLastName, String.CASE_INSENSITIVE_ORDER));
    }

    public void sortPatientsById() {
        patients.sort(Comparator.comparing(Patient::getPatientId, String.CASE_INSENSITIVE_ORDER));
    }
}
