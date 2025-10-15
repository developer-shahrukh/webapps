package com.thinking.machines.debtors.dao.*;
import com.thinking.machines.debtors.dto.*;
import com.thinking.machines.debtors.exception.*;


public class UnitOfMeasurementDAO
{
public void add(UnitOfMeasurementDTO unitOfMeasurement) throws DAOException
{
try
{
Connection connection=DAOConnection.getConnection();
PreparedStatement preparedStatement;
preparedStatement=connection.prepareStatement("select * from ac_uom where name=?");
preparedStatement.setString(1,unitOfMeasurement.getName());
ResultSet resultSet=preparedStatement.executeQuery();
if(resultSet.next()==true)
{
resultSet.close();
preparedStatement.close();
connection.close();
throw new DAOException("Unit Of Measurement : "+unitOfMeasurement.getName()+" exists.");
}
resultSet.close();
preparedStatement.close();
preparedStatement=connection.prepareStatement("insert into ac_uom (name) values(?)",Statement.RETURN_GENERATED_KEYS);
preparedStatement.setString(1,unitOfMeasurement.getName());
preparedStatement.executeUpdate();
resultSet=preparedStatement.getGeneratedKeys();
resultSet.next();
int code=resultSet.getInt(1);
resultSet.close();
preparedStatement.close();
connection.close();
unitOfMeasurement.setCode(code);
}catch(SQLException sqlException)
{
throw new DAOException(sqlException.getMessage()); // remove after testing
}
}
public List<UnitOfMeasurementDTO> getAll() throws DAOException
{
List<UnitOfMeasurementDTO> uoms;
uoms=new LinkedList<>();
try
{
Connection connection=DAOConnection.getConnection();
Statement statement;
statement=connection.createStatement();
ResultSet resultSet;
resultSet=statement.executeQuery("select * from ac_uom order by name");
UnitOfMeasurementDTO uomDTO;
int code;
String name;
while(resultSet.next())
{
code=resultSet.getInt("code");
name=resultSet.getString("name").trim(); // trim v v v v important
uomDTO=new UnitOfMeasurementDTO();
uomDTO.setCode(code);
uomDTO.setName(name);
uoms.add(uomDTO);
}
resultSet.close();
statement.close();
connection.close();
}catch(Exception exception)
{
throw new DAOException(exception.getMessage());
}
return uoms;
}
public UnitOfMeasurementDTO getByCode(int code) throws DAOException
{
try
{
Connection connection=DAOConnection.getConnection();
PreparedStatement preparedStatement;
preparedStatement=connection.prepareStatement("select * from ac_uom where code=?");
preparedStatement.setInt(1,code);
ResultSet resultSet;
resultSet=preparedStatement.executeQuery();
if(resultSet.next()==false)
{
resultSet.close();
preparedStatement.close();
connection.close();
throw new DAOException("Invalid unit of measurement code : "+code);
}
UnitOfMeasurementDTO UnitOfMeasurementDTO=new UnitOfMeasurementDTO();
UnitOfMeasurementDTO.setCode(resultSet.getInt("code"));
UnitOfMeasurementDTO.setName(resultSet.getString("name").trim());
resultSet.close();
preparedStatement.close();
connection.close();
return UnitOfMeasurementDTO;
}catch(Exception exception)
{
throw new DAOException(exception.getMessage());
}
}
public void update(UnitOfMeasurementDTO uomDTO) throws DAOException
{
try
{
int code=uomDTO.getCode();
String title=uomDTO.getName();
Connection connection=DAOConnection.getConnection();
PreparedStatement preparedStatement;
preparedStatement=connection.prepareStatement("select * from ac_uom where code=?");
preparedStatement.setInt(1,code);
ResultSet resultSet;
resultSet=preparedStatement.executeQuery();
if(resultSet.next()==false)
{
resultSet.close();
preparedStatement.close();
connection.close();
throw new DAOException("Invalid uom code : "+code);
}
resultSet.close();
preparedStatement.close();
preparedStatement=connection.prepareStatement("select * from ac_uom where name=? and code!=?");
preparedStatement.setString(1,name);
preparedStatement.setInt(2,code);
resultSet=preparedStatement.executeQuery();
if(resultSet.next()==true)
{
resultSet.close();
preparedStatement.close();
connection.close();
throw new DAOException(name+" exists.");
}
resultSet.close();
preparedStatement.close();
preparedStatement=connection.prepareStatement("update ac_uom set name=? where code=?");
preparedStatement.setString(1,name);
preparedStatement.setInt(2,code);
preparedStatement.executeUpdate();
preparedStatement.close();
connection.close();
}catch(Exception exception)
{
throw new DAOException(exception.getMessage());
}
}
public void deleteByCode(int code) throws DAOException
{
try
{
Connection connection=DAOConnection.getConnection();
PreparedStatement preparedStatement;
preparedStatement=connection.prepareStatement("select code from ac_uom where code=?");
preparedStatement.setInt(1,code);
ResultSet resultSet;
resultSet=preparedStatement.executeQuery();
if(resultSet.next()==false)
{
resultSet.close();
preparedStatement.close();
connection.close();
throw new DAOException("Invalid uom code : "+code);
}
/*
resultSet.close();
preparedStatement.close();
preparedStatement=connection.prepareStatement("select gender from employee where uom_code=?");
preparedStatement.setInt(1,code);
resultSet=preparedStatement.executeQuery();
if(resultSet.next())
{
resultSet.close();
preparedStatement.close();
connection.close();
throw new DAOException("Cannot delete uom as it has been alloted to employee");
}
*/
resultSet.close();
preparedStatement.close();
preparedStatement=connection.prepareStatement("delete from ac_uom where code=?");
preparedStatement.setInt(1,code);
preparedStatement.executeUpdate();
preparedStatement.close();
connection.close();
}catch(Exception exception)
{
throw new DAOException(exception.getMessage());
}
}
public boolean codeExist(int code) throws DAOException
{
boolean exists=false;
try
{
Connection connection=DAOConnection.getConnection();
PreparedStatement preparedStatement;
preparedStatement=connection.prepareStatement("select code from ac_uom where code=?");
preparedStatement.setInt(1,code);
ResultSet resultSet;
resultSet=preparedStatement.executeQuery();
exists=resultSet.next();
resultSet.close();
preparedStatement.close();
connection.close();
}catch(Exception exception)
{
throw new DAOException(exception.getMessage());
}
return exists;
}
}