package com.example.demo.controller;


import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.JWTService;
import com.example.demo.dto.Employee;
import com.example.demo.dto.EmployeeSimpleDTO;
import com.example.demo.dto.ExcelFile;
import com.example.demo.repository.EmployeeRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class EmployeeController
{

	@Autowired
	private EmployeeRepository emprepo;
	
	@Autowired
	private JWTService jwtService;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@GetMapping("/employees")
	@ResponseBody
	public String getAllEmployees(Model model,HttpSession session)
	{
		
		session.setAttribute("das", new String("qwaszxwqsaxzwsxzaqqwsxzaqwsxzaqwsx"));
		Employee emp = new Employee();
		model.addAttribute("Employee",emp);
	
		return "home";
	}
//	@GetMapping("/emp")
//	public String emp(@RequestParam("name")String name,@RequestParam("dob")  @DateTimeFormat(pattern = "yyyy-MM-dd") Date dob,@RequestParam("des")String des,@RequestParam("sal")int sal,@RequestParam("email")String email,@RequestParam("location")String location,@RequestParam("phn")String phn,@RequestParam("addr")String addr,@RequestParam("sysid")int sysid,@RequestParam("images")byte[] images)
//	{
//		String emptab="emp";
////		emprepo.insert( name, dob, des, sal, email, location, phn, addr, sysid,images);
//		return "redirect:/employees";
//	}
	 @GetMapping("/emplist")
	    public String showEmployees(Model model) {
	        List<Employee> employees = emprepo.fetchAll();
	        model.addAttribute("employees", employees);
	        return "dis"; // refers to employees.html
	    }
	 

	 
	 @GetMapping("/updateordelete")
	 @ResponseBody
	 public String deleteEmployee(@RequestParam("selectedIds") List<Integer> ids,
			 @RequestParam(name = "name",required = false)List<String>  name,
			 @RequestParam(name = "dob",required = false)  @DateTimeFormat(pattern = "yyyy-MM-dd") List<Date> dob,
			 @RequestParam(name = "des",required = false)List<String>  des,
			 @RequestParam(name="sal",required = false)List<Integer> sal,
			 @RequestParam(name="email",required = false)List<String> email,
			 @RequestParam(name="location",required = false)List<String> location,
			 @RequestParam(name="phn",required = false)List<String> phn,
			 @RequestParam(name="addr",required = false)List<String> addr,
			 @RequestParam(name="sysid",required = false)List<Integer> sysid,
			 @RequestParam(name="action") List<String> action)
	 {
		 
		 
		 if("update".equals(action.get(0))) {
			 emprepo.updateEmployee(ids,name,dob,des,sal,email,location,phn,addr,sysid);
		 }if("delete".equals(action.get(0))) {
			 emprepo.deleteEmployees(ids);
		 }
		
		 return "redirect:/emplist";
	 }
	 
	 @PostMapping("/empo")
	 public String savephoto(@ModelAttribute Employee emp, @RequestParam("image") MultipartFile file,Model model) throws IOException {

	     System.out.println(emp.getAddr());
	     System.out.println(emp.getDes());
	     System.out.println(emp.getEmail());
	     System.out.println(emp.getId());
	     System.out.println(emp.getLocation());
	     System.out.println(emp.getName());
	     System.out.println(emp.getPhn());
	     System.out.println(emp.getSal());
	     System.out.println(emp.getDob()); // Now this will be correctly parsed

		 
		 String message = "";
		 boolean error = false;
		 String regex = "^[-+]?\\d*(\\.\\d+)?$";
		 String regexForString="^[a-zA-Z]+$\r\n";
//		 String regexEmail = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\\\.[a-zA-Z]{2,6}$";
//		 System.out.println(emp.getName().matches(regex));
//		 System.out.println(emp.getName().equals(""));
//		 System.out.prilnt(emp.getDob());
//		 System.err.println("error");
		 if(emp.getName().equals("") || emp.getName().matches(regex)) {
			 error = true;
			 message = "name is not entered or given number as name";
			 model.addAttribute("isError",error);
				model.addAttribute("errorMessage",message);
			 return "home";
//		 }else if(! (emp.getDob()==null)) {
//			 error = true;
//			 message = "Date is null";
//			 model.addAttribute("isError",error);
//			 model.addAttribute("errorMessage",message);
		 }else if(emp.getDes().equals("") || emp.getDes().matches(regex)) {
			 error = true;
			 message = "designation is not entered";
			 model.addAttribute("isError",error);
			 model.addAttribute("errorMessage",message);
			 return "home";
		 }else if(!(emp.getSal()>1000 && emp.getSal()<1000000))
		 {
			 error=true;
			 message="Salary must be in range between 1000 to 1000000";
			 model.addAttribute("isError",error);
			 model.addAttribute("errorMessage",message);
			 return "home";
		 }else if(emp.getEmail().equals("") || emp.getEmail().matches(regex)) {
			 error=true;
			 message="email must not null and proper email structure";
			 model.addAttribute("isError",error);
			 model.addAttribute("errorMessage",message);
			 return "home";
		 }else {
			 
			 String phone = emp.getPhn();
			    if (phone == null || phone.length() != 10 || !phone.matches("\\d+")) {
			    	 error=true;
					 message="phn number must have 10 digits";
					 model.addAttribute("isError",error);
					 model.addAttribute("errorMessage",message);
			        return "home";
			    }

			    String address = emp.getAddr();
			    if (address != null) {
			        for (char c : address.toCharArray()) {
			            if (!Character.isLetterOrDigit(c) && c != '.' && c != '/' && c!=' ') {
			            error=true;
			   			 message="Address can only contain letters, digits, '.', and '/'";
			   			 model.addAttribute("isError",error);
			   			 model.addAttribute("errorMessage",message);
			                return "home";
			            }
			        }
			    }
			 
			 
			 
			 
		 }
		
	     String base64 = Base64.getEncoder().encodeToString(file.getBytes());
//	     System.out.println(".....................................................");
//	     System.out.println(base64);
		 
//		 emprepo.saveEmpAndPhoto(emp,base64);
	     emprepo.saveEmpAndPhoto(emp, base64);

//	     System.out.println(".....................................................");


	     return "redirect:/emplist";
	 }
	 @GetMapping("/empup")
	 @ResponseBody
	 public String Photo(@RequestParam("id") int id) {
		 System.out.println(id);
		 List<String> ji = emprepo.ret(id);
		 String ui = ji.get(0);
		 return ui;
	 }
	 
	 @GetMapping("/s")
	 public String retrive() {
		 return "New";
	 }
	 
	 @GetMapping("/reportemp")
	 public String sho(Model model) {

		 List<EmployeeSimpleDTO> employeeList =  emprepo.getAllEmployeeData();
//		 System.out.println(employeeList.get(0).getClass()+" class");
	     model.addAttribute("employees", employeeList);
	     return "employee-list"; 
	 }
	 
	 
	 @PostMapping("/qwerty")
	 public String saveToDb(@RequestParam("username") String username,@RequestParam("password") String password) {
		 
		 emprepo.savePasswordToDb(username,password);
		 return "registration";
	 }
	 
	 @GetMapping("/getregister")
	 public String home() {
		 return "registration";
	 }
	 
	 @GetMapping("/getHome")
	 public String homePage() {
		 return "dashboard";
	 }
	 
	 @GetMapping("/getFile")
	 public String upload() {
		 
		 
		 return "uploadExcel";
	 }
	 


	    @PostMapping("/uploadFile")
	    public String handleFileUpload(@RequestParam("file") MultipartFile file,Model model) {
	    	
	        try (InputStream is = file.getInputStream()) {

	            
	            Workbook workbook = WorkbookFactory.create(is);
	            Sheet sheet = workbook.getSheetAt(0);

	            for (Row row : sheet) {
	                if (row.getRowNum() == 0) continue;

	                
	                if (row == null || row.getCell(0) == null) continue;

	                
	                String sNo = getCellValue(row.getCell(0)); 
	                String empName = getCellValue(row.getCell(1)); 
	                String empNumber = getCellValue(row.getCell(2)); 
	                String doj = getCellValue(row.getCell(3)); 
	                String salary = getCellValue(row.getCell(4));
	                
	                
	                System.out.println(sNo);
	                System.out.println(empName);
	                System.out.println(empNumber);
	                System.out.println(doj);
	                System.out.println(salary);
	                
	                String regexForString = "^[A-Za-z ]+$";
	                String regexForNumber = "^[1-9][0-9]*$";
	                String regexForDate = "";
	                if(!empName.matches(regexForString)) {
	                	model.addAttribute("error",true);

	                	model.addAttribute("errorMsg","do not add special charecter or numbers");
	                	return "uploadExcel";
	                }
	                
	                if (!empNumber.matches(regexForNumber)) {
	                	model.addAttribute("error",true);

	                	model.addAttribute("errorMsg","do not add string in this column emp number");
	                	return "uploadExcel";
	                }
	                
	                if (!doj.matches("^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/[0-9]{4}$")) {
	                	model.addAttribute("error",true);

	                	model.addAttribute("errorMsg","Invalid Date format");
	                	return "uploadExcel";
	                }
	                if(!salary.matches("^-?\\d+(\\.\\d+)?$"))
	                {
	                	model.addAttribute("error",true);
	                	model.addAttribute("errorMsg","Invalid salary fromat");
	                	return "uploadExcel";
	                }

	                
	                emprepo.saveFileDataToDb(sNo, empName, empNumber, doj, salary);
	            }
	            workbook.close();
	            return "redirect:/getHome";

	        } catch (Exception e) {
	            e.printStackTrace();
	            return "Error reading Excel file: " + e.getMessage();
	        }
	    }
		private String getCellValue(Cell cell) {
			// TODO Auto-generated method stub
			if (cell == null) return "";

		    switch (cell.getCellType()) {
		        case STRING:
		            return cell.getStringCellValue();

		        case NUMERIC:
		            if (DateUtil.isCellDateFormatted(cell)) {
		                return new SimpleDateFormat("dd/MM/yyyy").format(cell.getDateCellValue());
		            } else {
		                return String.valueOf((int) cell.getNumericCellValue()); // Avoid 1.0, 2.0
		            }

		        case BOOLEAN:
		            return String.valueOf(cell.getBooleanCellValue());

		        case FORMULA:
		            FormulaEvaluator evaluator = cell.getSheet().getWorkbook().getCreationHelper().createFormulaEvaluator();
		            return getCellValue(evaluator.evaluateInCell(cell));

		        default:
		            return "";
		    }
		}
		
		
		@GetMapping("/getExcelData")
		public String getExcelData(Model model) {
			List<ExcelFile> excel = emprepo.getExcelData();
			System.out.println();
			model.addAttribute("excel",excel);
			return "getExcel";
		}
		
		
		
		@GetMapping("/district")
		public String dist(@RequestParam int number,Model model) {
//			System.out.println(number);
			List<ExcelFile> data = emprepo.selectDataFromExcelUsingId(number);
			model.addAttribute("option_data",emprepo.getUniqueData());
			model.addAttribute("ddata",data);
			return "getDataUsingEmpNumber";
		}
		
		@GetMapping("/get")
		public String fdsa(Model model) {
			
			model.addAttribute("option_data",emprepo.getUniqueData());
//			System.out.println(emprepo.getUniqueData().get(0).getClass());
			return "getDataUsingEmpNumber";
		}
		
		
		
		@GetMapping("/empDetails")
		public ResponseEntity<Map<String, Object>> bankDetails(@RequestParam(value = "id", required = false) Integer id) {
		    Map<String, Object> data = new HashMap<>();

		    try {
		        Employee emp = emprepo.getEmpDetailsUsingId(id);
		        if (emp == null) {
		            data.put("errorName", "No ID found in the database");
		        } else {
		            data.put("name", emp.getName());
		            data.put("des", emp.getDes());
		            data.put("sal", emp.getSal());
		            data.put("email", emp.getEmail());
		            data.put("errorName", ""); // No error
		        }
		        return ResponseEntity.ok(data);
		    } catch (Exception e) {
		        data.put("errorName", "Something went wrong or invalid ID");
		        return ResponseEntity.ok(data);
		    }
		}

			
			@GetMapping("/formDetails")
			public String ma() {
				return "newForm";
			}
			
			
			@GetMapping("/getSample")
			@ResponseBody
			public String jim() {
				return "hello sai";
			}
			
			
			
			@GetMapping("/login")
			@ResponseBody
			public String login(@RequestParam String username,@RequestParam String password){
				
				System.out.println("Username: " + username);
				System.out.println("Password: " + password);
				Authentication authentication = authenticationManager
						.authenticate(new UsernamePasswordAuthenticationToken(username,password));
				System.out.println("Authentication: " + authentication.isAuthenticated());
				if(authentication.isAuthenticated())
					return jwtService.generateToken(username);
				else
					return "Login Failed";

			}
			
			
			
		
	 
}
