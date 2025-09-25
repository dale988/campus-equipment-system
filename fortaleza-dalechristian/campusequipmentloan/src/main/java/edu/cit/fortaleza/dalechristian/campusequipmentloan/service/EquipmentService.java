package edu.cit.fortaleza.dalechristian.campusequipmentloan.service;

import edu.cit.fortaleza.dalechristian.campusequipmentloan.entity.EquipmentEntity;
import edu.cit.fortaleza.dalechristian.campusequipmentloan.repository.EquipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EquipmentService {
    @Autowired
    EquipmentRepository erepo;

    public EquipmentService(){

    }

    public EquipmentEntity postEquipment(EquipmentEntity equipment){
        return erepo.save(equipment);
    }

    public List<EquipmentEntity>getAllEquipment(){
        return erepo.findAll();
    }

    public EquipmentEntity getEquipmentByName(String equipmentName)throws Exception{
        if(erepo.findByEquipmentName(equipmentName)!=null)
            return erepo.findByEquipmentName(equipmentName);
        else
            throw new Exception("There is no equipment that is named" + equipmentName + " in the list");
    }

    @SuppressWarnings("finally")
    public EquipmentEntity putEquipment(int EquipmentId, EquipmentEntity newEquipmentDetails) {
        EquipmentEntity equipment = new EquipmentEntity();

        try {
            equipment = erepo.findById(EquipmentId).get();
            equipment.setName(newEquipmentDetails.getName());
        }catch(Exception ex) {
            throw new Exception("There is no admin with the id" + EquipmentId + " in the system!");
        }finally {
            return erepo.save(equipment);
        }
    }

    public String deleteEquipment(int EquipmentId){
        String msg = "";
        erepo.deleteById(EquipmentId);
        msg = "equipment" + EquipmentId + "is successfully deleted!";
        return msg;
    }

}