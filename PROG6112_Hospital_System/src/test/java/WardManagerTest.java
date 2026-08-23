import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WardManagerTest {
    private WardManager manager;

    @BeforeEach
    public void setUp() {
        manager = new WardManager();
    }

    @Test
    public void testRegisterPatient() {
        Patient p = new Patient("P01", "John", "Doe", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        assertTrue(manager.registerPatient(p));
        assertEquals(1, manager.getPatients().size());
    }

    @Test
    public void testPreventDuplicatePatientId() {
        Patient p1 = new Patient("P01", "John", "Doe", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P01", "Jane", "Smith", 25, "Female", "Fever", PatientCategory.EMERGENCY);
        manager.registerPatient(p1);
        assertFalse(manager.registerPatient(p2));
    }

    @Test
    public void testSearchPatient() {
        Patient p = new Patient("P01", "John", "Doe", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        manager.registerPatient(p);
        assertNotNull(manager.findPatientById("P01"));
        assertNull(manager.findPatientById("P99"));
    }

    @Test
    public void testUpdatePatientDetails() {
        Patient p = new Patient("P01", "John", "Doe", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        manager.registerPatient(p);
        assertTrue(manager.updatePatient("P01", "Johnny", "Doe", 31, "Male", "Recovered"));
        assertEquals("Johnny", manager.findPatientById("P01").getFirstName());
    }

    @Test
    public void testDeletePatient() {
        Patient p = new Patient("P01", "John", "Doe", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        manager.registerPatient(p);
        assertTrue(manager.deletePatient("P01"));
        assertNull(manager.findPatientById("P01"));
    }

    @Test
    public void testAllocateAndReleaseBed() {
        Inpatient inp = new Inpatient("P02", "Alice", "Brown", 45, "Female", "Surgery", null, null);
        manager.registerPatient(inp);

        assertTrue(manager.allocateBed("P02", "B01"));
        assertEquals("B01", inp.getBedNumber());

        assertTrue(manager.releaseBed("B01"));
        assertNull(inp.getBedNumber());
    }

    @Test
    public void testPreventAllocatingOccupiedBed() {
        Inpatient inp1 = new Inpatient("P01", "Alice", "Brown", 45, "Female", "Surgery", null, null);
        Inpatient inp2 = new Inpatient("P02", "Bob", "Green", 50, "Male", "Cardiac", null, null);
        manager.registerPatient(inp1);
        manager.registerPatient(inp2);

        manager.allocateBed("P01", "B01");
        assertFalse(manager.allocateBed("P02", "B01"));
    }

    @Test
    public void testPreventBedAllocationWhenFull() {
        for (int i = 1; i <= 20; i++) {
            String id = "P" + i;
            Inpatient inp = new Inpatient(id, "Test", "User" + i, 30, "Male", "Observation", null, null);
            manager.registerPatient(inp);
            String bedCode = String.format("B%02d", i);
            manager.allocateBed(id, bedCode);
        }

        Inpatient extraInp = new Inpatient("P21", "Extra", "User", 30, "Female", "Observation", null, null);
        manager.registerPatient(extraInp);
        assertFalse(manager.allocateBed("P21", "B01"));
    }

    @Test
    public void testSortPatientsBySurname() {
        Patient p1 = new Patient("P01", "John", "Zebra", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P02", "Alice", "Apple", 25, "Female", "Fever", PatientCategory.EMERGENCY);
        manager.registerPatient(p1);
        manager.registerPatient(p2);

        manager.sortPatientsByLastName();
        assertEquals("Apple", manager.getPatients().get(0).getLastName());
    }
}
