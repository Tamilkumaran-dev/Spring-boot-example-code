package com.example.RelationalDBInSpringBoot.repository.OneToManyRepo;

import com.example.RelationalDBInSpringBoot.entity.OneToMany.EmpDepartment;
import org.hibernate.metamodel.internal.EmbeddableCompositeUserTypeInstantiator;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpDeptRepo extends JpaRepository<EmpDepartment,Integer> {
}
