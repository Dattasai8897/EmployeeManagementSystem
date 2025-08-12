package com.example.demo.repository;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Blob;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.dto.Employee;

import com.example.demo.dto.EmployeeSimpleDTO;
import com.example.demo.dto.ExcelFile;
import com.example.demo.dto.UsersFromDb;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;

@Repository
public class EmployeeRepository extends Object
{
	@PersistenceContext
	private EntityManager entitymanager;
	
	
	@Transactional
	public int insert(String name,Date dob,String des,int sal,String email,String location,String phn,String addr,int sysid)
	{
		String s="INSERT into emp(name,dob,des,sal,email,location,phn,addr,sys_id,images) values (:name,:dob,:des,:sal,:email,:location,:phn,:addr,:sysid)";
		Query query=entitymanager.createNativeQuery(s);
//		query.setParameter("id", id);
		query.setParameter("name", name);
		query.setParameter("dob", dob);
		query.setParameter("des", des);
		query.setParameter("sal", sal);
		query.setParameter("email",email);
		query.setParameter("location",location);
		query.setParameter("phn",phn);
		query.setParameter("addr",addr);
		query.setParameter("sysid",sysid);
//		query.setParameter("images", images);
		return query.executeUpdate();
	}
	public List<Employee> fetchAll()
	{
		String sql="select id,name,dob,des,sal,email,location,phn,addr,sys_id,delphn from emp where emp_status is NULL";
		Query q=entitymanager.createNativeQuery(sql);
		 List<Object[]> rows = q.getResultList();
	     List<Employee> employees = new ArrayList<>();
	     
	     for (Object[] row : rows) {
	            Employee emp = new Employee();
	            emp.setId((int) ((Number) row[0]).intValue());
	            emp.setName(row[1].toString());
	            emp.setDob((Date)row[2]);
	            emp.setDes(row[3].toString());
	            emp.setSal((int) ((Number) row[4]).intValue());
	            emp.setEmail(row[5].toString());
	            emp.setLocation(row[6].toString());
	            emp.setPhn(row[7].toString());
	            emp.setAddr(row[8].toString());
	            emp.setSysid((int) ((Number) row[9]).intValue());
//	            emp.setDelph(row[10].toString());
	            if(row[10]!=null) {
	            	emp.setDelph(row[10].toString());
	            }
	            else {
	            	emp.setDelph("0");
	            }
//	            emp.setImages((String) row[9].toString());
	            employees.add(emp);
	        }
	        return employees;
	}
	        
//	        public List<Employee> getAllEmployees() {
//	            String hql = "SELECT new com.example.demo.dto.Employee(e.id, e.name, e.dob, e.des, e.sal, e.email, e.location, e.phn, e.addr, e.sysid) FROM Employee e";
//	            Query query = entitymanager.createQuery(hql);
//	            return query.getResultList();
//	        }
	@Transactional
    public void deleteEmployees(List<Integer> ids) {
        String sql = "DELETE FROM emp WHERE id = ?";
        String sqlDeleteIdimage = "delete from idimage where id = ?";
        for (int id : ids) {
        	Query q =entitymanager.createNativeQuery(sqlDeleteIdimage);
        	q.setParameter(1, id);
        	q.executeUpdate();
        	
        	
        }
        
        for (int id : ids) {
        	Query q =entitymanager.createNativeQuery(sql);
        	q.setParameter(1, id);
        	q.executeUpdate();
        	
        	
        }
    }
//	@Transactional
//	public void updateEmployee(List<Integer> ids, List<String> name, List<Date> dob, List<String> des, List<Integer> sal,
//			List<String> email, List<String> location, List<String> phn, List<String> addr, List<Integer> sysid) {
//		String sql = "UPDATE emp SET name = ?, dob = ?, des = ?, sal = ?, " +
//              "email = ?, location = ?, phn = ?, addr = ?, sys_id = ?" +
//              "WHERE id = ?";
//		for(int i = 0; i< ids.size(); i++) {
//			Query q = entitymanager.createNativeQuery(sql);
//			Query selq = entitymanager.createNativeQuery("select phn from emp");
//			List<String> prephn = selq.getResultList();
//			if(!phn.contains(prephn.get(i))) {
//				
//			}
//			
//			
//			selq.setParameter(1, i);
//			q.setParameter(1, name.get(i));
//	        q.setParameter(2, dob.get(i));
//	        q.setParameter(3, des.get(i));
//	        q.setParameter(4, sal.get(i));
//	        q.setParameter(5, email.get(i));
//	        q.setParameter(6, location.get(i));
//	        q.setParameter(7, phn.get(i));
//	        q.setParameter(8, addr.get(i));
//	        q.setParameter(9, sysid.get(i));
////	        
//	        q.setParameter(10, ids.get(i));
//	        q.executeUpdate();
//		}
//	}
	@Transactional
	public void updateEmployee(List<Integer> ids, List<String> name, List<Date> dob, List<String> des, List<Integer> sal,
	        List<String> email, List<String> location, List<String> phn, List<String> addr, List<Integer> sysid) {

		
		System.out.println(ids);
	    for (int i = 0; i < ids.size(); i++) {
	        // First fetch the current phone number from the DB
	        Query selq = entitymanager.createNativeQuery("SELECT phn FROM emp WHERE id = ?");
	        selq.setParameter(1, ids.get(i));
	        String existingPhn = (String) selq.getSingleResult();

	        boolean isPhnChanged = !existingPhn.equals(phn.get(i));

	        // Choose SQL based on whether phone number changed
	        String sql;
	        if (isPhnChanged) {
	            sql = "UPDATE emp SET name = ?, dob = ?, des = ?, sal = ?, email = ?, location = ?, phn = ?, addr = ?, sys_id = ?, delphn = ? ,emp_status=? WHERE id = ?";
	        } else {
	            sql = "UPDATE emp SET name = ?, dob = ?, des = ?, sal = ?, email = ?, location = ?, phn = ?, addr = ?, sys_id = ? ,emp_status=? WHERE id = ?";
	        }

	        Query q = entitymanager.createNativeQuery(sql);
	        q.setParameter(1, name.get(i));
	        q.setParameter(2, dob.get(i));
	        q.setParameter(3, des.get(i));
	        q.setParameter(4, sal.get(i));
	        q.setParameter(5, email.get(i));
	        q.setParameter(6, location.get(i));
	        q.setParameter(7, phn.get(i));
	        q.setParameter(8, addr.get(i));
	        q.setParameter(9, sysid.get(i));
//	        q.setParameter(10, 'A');

	        if (isPhnChanged) {
	            q.setParameter(10, existingPhn); // old_phn
	            q.setParameter(11, 'A');
	            q.setParameter(12, ids.get(i));  // id
	        } else {
	            q.setParameter(11, ids.get(i));  // id
	            q.setParameter(10, 'A');
	        }

	        q.executeUpdate();
	    }
	}



	@Transactional
	public void savePhoto(String file, int id) {
		// TODO Auto-generated method stub
		
		String sql = "update emp set images= ? where id = ?";
		Query q  =entitymanager.createNativeQuery(sql);
		q.setParameter(1, file);
		q.setParameter(2, id);
		q.executeUpdate();
		
	}
	@Transactional
	public List<String> ret(int id) {
		// TODO Auto-generated method stub
		Query q=entitymanager.createNativeQuery("select images from emp where id=?");
		q.setParameter(1,id);
//		q.execute();
		List<String> e=q.getResultList();
		return e;
		
	}
	@Transactional
	public void saveEmpAndPhoto(Employee emp, String file) {
		// TODO Auto-generated method stub
		String sqlAddingidAndImage = "insert into idimage(id,image) values (?,?)";
		String sqlAddingEmp = "insert into emp(name,dob,des,sal,email,location,phn,addr,sys_id) values(?,?,?,?,?,?,?,?,?)";
		
		
		Query query=entitymanager.createNativeQuery(sqlAddingEmp);
//		query.setParameter("id", id);
		query.setParameter(1, emp.getName());
		query.setParameter(2, emp.getDob());
		query.setParameter(3, emp.getDes());
		query.setParameter(4, emp.getSal());
		query.setParameter(5,emp.getEmail());
		query.setParameter(6,emp.getLocation());
		query.setParameter(7,emp.getPhn());
		query.setParameter(8,emp.getAddr());
		query.setParameter(9,emp.getSysid());
		
		query.executeUpdate();
		
		System.out.println("emp exe is clicked");
		
		String SQLselectImage = "select id from emp where name=? and dob=? and des=? and sal=? and email=? and location=? and phn=? and addr=? and sys_id=?";
		Query q=entitymanager.createNativeQuery(SQLselectImage);
		q.setParameter(1, emp.getName());
		q.setParameter(2, emp.getDob());
		q.setParameter(3, emp.getDes());
		q.setParameter(4, emp.getSal());
		q.setParameter(5,emp.getEmail());
		q.setParameter(6,emp.getLocation());
		q.setParameter(7,emp.getPhn());
		q.setParameter(8,emp.getAddr());
		q.setParameter(9,emp.getSysid());
		 List<Integer> rows = q.getResultList();
//		 System.out.println(rows);
		 
		 
		 Query QAdd=entitymanager.createNativeQuery(sqlAddingidAndImage);
		 QAdd.setParameter(1, rows.get(0));
		 QAdd.setParameter(2, file);
		 QAdd.executeUpdate();
//		 System.err.println(k);
		
		
	}
	@Transactional
	public void savePasswordToDb(String username, String password) {
		// TODO Auto-generated method stub
		String sql = "insert into users values(?,?,?)";
		String sqlA = "insert into authorities values(?,?)";
		
		System.out.println("db user pass");
		Query q = entitymanager.createNativeQuery(sql);
		q.setParameter(1, username);
		q.setParameter(2, password);
		q.setParameter(3, true);
		q.executeUpdate();
		
		Query query = entitymanager.createNativeQuery(sqlA);
		query.setParameter(1, username);
		query.setParameter(2, "user");
		query.executeUpdate();
	}
//	public List<EmployeeImageDTO[]> getPhotoAndData() {
//		// TODO Auto-generated method stub
//		
//		String sql = "SELECT e.id,e.name,e.dob,e.des,e.sal,e.email,e.location,e.phn,e.addr,e.sys_id,e.image FROM emp INNER JOIN idimage ON emp.id = idimage.id";
//		Query q = entitymanager.createNativeQuery(sql);
//		List<Object[]> getImagesWithData = q.getResultList();
//		List<EmployeeImageDTO> list = new ArrayList<>();
//		for (Object[] row : getImagesWithData) {
//	        EmployeeImageDTO dto = new EmployeeImageDTO(
//	    
//		  ((Number) row[0]).intValue(),           // e.id
//          (String) row[1],                        // e.name
//          (Date) row[2],                          // e.dob
//          (String) row[3],                        // e.des
//          (BigDecimal) row[4],                    // e.sal
//          (String) row[5],                        // e.email
//          (String) row[6],                        // e.location
//          (String) row[7],                        // e.phn
//          (String) row[8],                        // e.addr
//          (BigDecimal) row[9],                    // e.sys_id
//          (String) row[10]                        // i.image
//      );
//      list.add(dto);
//		
//	}
	
//	public List<EmployeeSimpleDTO> getAllEmployeeData() {
//	    String sql = "SELECT e.id, e.name, e.dob, e.sal, e.des, e.location, e.phn, e.email, e.sys_id, e.addr " +
//	                 "FROM emp e INNER JOIN idimage i ON e.id = i.id";
//
//	    List<Object[]> results = entitymanager.createNativeQuery(sql).getResultList();
//
//	    List<EmployeeSimpleDTO> dtos = new ArrayList<>();
//	    for (Object[] row : results) {
//	    	EmployeeSimpleDTO dto = new EmployeeSimpleDTO(
//	            ((Integer) row[0]).intValue(),         // id
//	            (String) row[1],                      // name
//	            (Date) row[2],                        // dob
//	            (Integer) row[3],                  // sal
//	            (String) row[4],                      // des
//	            (String) row[5],                      // location
//	            (String) row[6],                      // phn
//	            (String) row[7],                      // email
//	            (Integer) row[8],                  // sys_id
//	            (String) row[9]                       // addr
//	        );
//	        dtos.add(dto);
//	    }
//
//	    return dtos;
//	}
	
	public List<EmployeeSimpleDTO> getAllEmployeeData() {
//	    String sql = "SELECT id as id_emp, name, dob, sal, des, location, phn, email, sys_id, addr, image " +
//	                 "FROM emp INNER JOIN idimage ON emp.id = idimage.id";
		String sql = "SELECT e.id, e.name, e.dob, e.sal, e.des, e.location, e.phn, e.email, e.sys_id, e.addr, i.image " +
	             "FROM emp e INNER JOIN idimage i ON e.id = i.id where emp_status='A'";


	    List<Object[]> results = entitymanager.createNativeQuery(sql).getResultList();

	    List<EmployeeSimpleDTO> dtos = new ArrayList<>();
	    for (Object[] row : results) {
	        EmployeeSimpleDTO dto = new EmployeeSimpleDTO(
	            ((Number) row[0]).intValue(),           // id
	            (String) row[1],                        // name
	            (Date) row[2],                          // dob
	            ((BigDecimal) row[3]).intValue(),       // sal
	            (String) row[4],                        // des
	            (String) row[5],                        // location
	            (String) row[6],                        // phn
	            (String) row[7],                        // email
	            ((BigDecimal) row[8]).intValue(),       // sys_id
	            (String) row[9],   
	            (String) row[10]// addr
	        );
	        dtos.add(dto);
	    }

	    return dtos;
	}
	@Transactional
	public void saveFileDataToDb(String sNo, String empName, String empNumber, String doj, String salary) throws ParseException {
		// TODO Auto-generated method stub
		// Step 1: Parse the string into java.util.Date
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date utilDate = sdf.parse(doj);

        // Step 2: Convert java.util.Date to java.sql.Date
        java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());
		String sql = "insert into excel values(?,?,?,?,?)";
		Query q =entitymanager.createNativeQuery(sql);
		q.setParameter(1, Integer.valueOf(sNo));
		q.setParameter(2, empName);
		q.setParameter(3,  Integer.valueOf(empNumber));
		q.setParameter(4,sqlDate);
		q.setParameter(5, Double.valueOf(salary));
		q.executeUpdate();
		
	}
	public List<ExcelFile> getExcelData() {
		// TODO Auto-generated method stub
		
		String aql = "select * from excel";
		List<ExcelFile> dtos = new ArrayList<>();
		List<Object[]> excel  =  entitymanager.createNativeQuery(aql).getResultList();
		
		for(Object[] row:excel) {
			ExcelFile file = new ExcelFile(
					
					 ((Number) row[0]).intValue(),
					 (String) row[1],    
					 (Date) row[3],
					 ((Number) row[4]).doubleValue(),
					 ((Number) row[2]).intValue()
					 
					

					
					
					);
			dtos.add(file);
		}
		return dtos;
	}
	public List<ExcelFile> selectDataFromExcelUsingId(int number) {
		// TODO Auto-generated method stub
		
		String aql = "select * from excel where emp_number=?";
		List<ExcelFile> dtos = new ArrayList<>();
		Query data  =  entitymanager.createNativeQuery(aql);
		data.setParameter(1, number);
		
		List<Object[]> excel = data.getResultList();
		
		for(Object[] row:excel) {
			ExcelFile file = new ExcelFile(
					
					 ((Number) row[0]).intValue(),
					 (String) row[1],    
					 (Date) row[3],
					 ((Number) row[4]).doubleValue(),
					 ((Number) row[2]).intValue()
					 
					

					
					
					);
			dtos.add(file);
		}
		return dtos;
		
		
		
	}
	public List<Integer> getUniqueData() {
		// TODO Auto-generated method stub
		String sql = "select distinct emp_number from excel";
		Query data =  entitymanager.createNativeQuery(sql);
		List<Integer> excel = data.getResultList();
		List<Integer> num = new ArrayList<>();
		
		
		
		
		return excel;
	}
	
	@Transactional
	public Employee getEmpDetailsUsingId(int i) {
		// TODO Auto-generated method stub
		
		String sql = "select name,des,sal,email from emp where id = ?";
		Query emp = entitymanager.createNativeQuery(sql);
		emp.setParameter(1, i);
		 Object[] result = (Object[]) emp.getSingleResult(); // Cast to Object[]

		    Employee empo = new Employee();
		    empo.setName(result[0].toString());
		    empo.setDes(result[1].toString());
		    empo.setSal(((Number) result[2]).intValue());
		    empo.setEmail(result[3].toString());

		    return empo;		
	}



	

//	@Transactional
//	public void updateEmployee(List<Integer> ids, List<String> name, Date dob, List<String> des, List<Integer> sal,
//			List<String> email, List<String> location, List<String> phn, List<String> addr, List<Integer> sysid) {
//		String sql = "UPDATE emp SET name = :name, dob = :dob, des = :des, sal = :sal, " +
//                "email = :email, location = :location, phn = :phn, addr = :addr, sys_id = :sysid " +
//                "WHERE id = :ids";
//		for(int id:ids) {
//			Query q = entitymanager.createNativeQuery(sql);
//	        q.setParameter("name", name);
//	        q.setParameter("dob", dob);
//	        q.setParameter("des", des);
//	        q.setParameter("sal", sal);
//	        q.setParameter("email", email);
//	        q.setParameter("location", location);
//	        q.setParameter("phn", phn);
//	        q.setParameter("addr", addr);
//	        q.setParameter("sysid", sysid);
//	        q.setParameter("ids", id);
//	        q.executeUpdate();
//		}
		
//	}
	
	
	public UsersFromDb findByUserNamekim(String username) {
		String sql = "select username,password from users where username = ?";
		Query q = entitymanager.createNativeQuery(sql);
		q.setParameter(1, username);
		List<Object[]> op = q.getResultList();
		   if (op.isEmpty()) {
		        return null;  // important: return null if user not found
		    }
		UsersFromDb userf = new UsersFromDb();
		for(Object[] o:op) {
			
			userf.setUsername(o[0].toString());
			userf.setPassword(o[1].toString());
		}
		return userf;
	}
	
    
}
