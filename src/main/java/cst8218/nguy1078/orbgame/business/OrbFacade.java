/*
 * Copyright (c), Eclipse Foundation, Inc. and its licensors.
 *
 * All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Distribution License v1.0, which is available at
 * https://www.eclipse.org/org/documents/edl-v10.php
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */

/**
 * This class provides database access and management for Orb entities.
 * 
 * It extends the AbstractFacade class to perform common CRUD operations 
 * (create, read, update, delete) using the JPA EntityManager. The class 
 * acts as the connection between the RESTful API and the database, 
 * allowing the application to save and retrieve Orb data efficiently.
 */

package cst8218.nguy1078.orbgame.business;

import cst8218.nguy1078.orbgame.entity.Orb;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 *
 * @author Hieu Long Nguyen
 */
@Stateless
public class OrbFacade extends AbstractFacade<Orb> {
    @PersistenceContext(unitName = "my_persistence_unit")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public OrbFacade() {
        super(Orb.class);
    }

}
