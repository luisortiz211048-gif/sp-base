package com.empresa.paymentservice.infrastructure.adapters.output.persistence.account;

import org.springframework.stereotype.Component;
import com.empresa.paymentservice.domain.models.Account;
import com.empresa.paymentservice.domain.port.output.AccountRepositoryPort;
import com.empresa.paymentservice.infrastructure.adapters.output.persistence.user.UserEntity;
<<<<<<< HEAD
import com.empresa.paymentservice.infrastructure.adapters.output.persistence.user.UserJpaRepository; // 🚨 Necesitas importar el repo del papá
=======
import com.empresa.paymentservice.infrastructure.adapters.output.persistence.user.UserJpaRepository; 
>>>>>>> testing

/**
 * AccountPersistenceAdapter con mapeo directo corregido para 2 tablas relacionales
 */
@Component
public class AccountPersistenceAdapter implements AccountRepositoryPort {

    private final AccountJpaRepository accountJpaRepository;
<<<<<<< HEAD
    private final UserJpaRepository userJpaRepository; // 🚨 1. INVITADO CLAVE: Repositorio del papá

    // Inyección de ambos repositorios por constructor
=======
    private final UserJpaRepository userJpaRepository; 

>>>>>>> testing
    public AccountPersistenceAdapter(AccountJpaRepository accountJpaRepository, UserJpaRepository userJpaRepository) {
        this.accountJpaRepository = accountJpaRepository;
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public Account getAccountById(Long id) {
        return accountJpaRepository.findById(id)
                .map(entity -> new Account(entity.getId(), entity.getAmount(), entity.getType(), entity.getUser().getId())) // 🚨 Corregido: Agregado entity.getUser().getId()
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada en la base de datos"));
    }

    @Override
    public Account createAccount(Account account) {
        // 🚨 2. BUSCAR AL PAPÁ: Obligatorio antes de guardar el hijo
        UserEntity userEntity = userJpaRepository.findById(account.getUserId())
                .orElseThrow(() -> new RuntimeException("No se puede crear la cuenta: El usuario no existe en Docker"));

        // Mapeo directo: Le pasas el objeto 'userEntity' al constructor de Lombok de tu AccountEntity
        AccountEntity entity = new AccountEntity(account.getId(), account.getAmount(), account.getType(), userEntity);
        AccountEntity savedEntity = accountJpaRepository.save(entity);
        
        // Mapeo de salida: Sacas el ID del usuario relacional para armar tu modelo puro
        return new Account(savedEntity.getId(), savedEntity.getAmount(), savedEntity.getType(), savedEntity.getUser().getId());
    }

    @Override
    public Account updateAccount(Long id, Account account) {
        AccountEntity existingEntity = accountJpaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se puede actualizar, la cuenta no existe"));
        
        // 🚨 3. VALIDAR NUEVO DUEÑO: Si te cambian el userId, buscas al nuevo papá
        UserEntity nuevoDuenio = userJpaRepository.findById(account.getUserId())
                .orElseThrow(() -> new RuntimeException("El nuevo usuario dueño no existe"));
        
        existingEntity.setAmount(account.getAmount());
        existingEntity.setType(account.getType());
        existingEntity.setUser(nuevoDuenio); // Asignas el nuevo amarre
        
        AccountEntity updatedEntity = accountJpaRepository.save(existingEntity);
        return new Account(updatedEntity.getId(), updatedEntity.getAmount(), updatedEntity.getType(), updatedEntity.getUser().getId());
    }

    @Override
    public Account deleteAccount(Long id) {
        AccountEntity entity = accountJpaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se puede eliminar, la cuenta no existe"));
        
        // Antes de destruirlo de Postgres, mapeas los 4 campos del dominio para retornarlo
        Account accountBeforeDelete = new Account(entity.getId(), entity.getAmount(), entity.getType(), entity.getUser().getId());
        accountJpaRepository.deleteById(id);
        
        return accountBeforeDelete;
    }
}
