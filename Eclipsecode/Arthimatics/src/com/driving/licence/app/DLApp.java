package com.driving.licence.app;
//package com.operation.oder;
public class DLApp {

	public static void main(String[] args) {
		int drivingLic = Integer.parseInt(args[0]);
		// int age = 18;

		boolean result = drivingLic >= 18;
		System.out.println("check your Elgible to take Driving Test :" + result);

		DLApp app = new DLApp();
		app.toMakeProcess();
		app.uploadDocuments();

	}

	void toMakeProcess() {
		String name = "Umesh";
		String aadhar = "290122648501";
		String phNum = "9380376619";
		double height = 5.8;
		String vechiType = "Two Wheller";
		boolean asAadharproof = true;
		boolean hasAgeProof = true;
		boolean hasMedicalcertificate = false;
		int age = 22;

		boolean eligible = age >= 18 && asAadharproof && hasAgeProof || hasMedicalcertificate;
		System.out.println("Name          :" + name);
		System.out.println("Vechicle type :" + vechiType);
		System.out.println("Aadhar 	:" + aadhar);
		System.out.println("Phone Number 	:" + phNum);
		System.out.println("Height 		:" + height);
		System.out.println("Elgible For All Documents :" + eligible);

	}

	void uploadDocuments() {

		String photoFileName = "passport_photo.jpg";
		long photoSizeBytes = 100L;
		String documentsPdfName = "aadhaar_proof.pdf";
		long pdfSizeBytes = 110L;
		long maxPhotoBytes = 250L;
		boolean validPhoto = photoFileName.endsWith(".jpg") && photoSizeBytes <= maxPhotoBytes;
		boolean validPdf = documentsPdfName.endsWith(".pdf") && pdfSizeBytes <= 128;
		System.out.println("You have Valid Photo :" + validPhoto);
		System.out.println("You have valid PDf   :" + validPdf);
	}
}
