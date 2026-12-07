package hospital;

import hospital.controller.HospitalController;
import hospital.repository.DoctorRepository;
import hospital.repository.PatientRepository;
import hospital.view.ConsoleView;

public class Main {

    public static void main(String[] args) {

        PatientRepository patientRepository = new PatientRepository();
        DoctorRepository doctorRepository = new DoctorRepository();

        HospitalController controller = new HospitalController(
            patientRepository,
            doctorRepository
        );

        ConsoleView view = new ConsoleView(controller);

        view.start();
    }
}