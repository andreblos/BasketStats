package com.inflowia.basketstats.config;

import jakarta.annotation.sql.DataSourceDefinition;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;

@Singleton
@Startup
@DataSourceDefinition(
  name = "java:global/jdbc/BasketDS",
  className = "org.postgresql.ds.PGSimpleDataSource",
  serverName = "127.0.0.1",   // força IPv4
  portNumber = 5433,         
  databaseName = "basketstats",
  user = "basket",
  password = "basket",
  properties = { "ssl=false" }
)
public class DataSourceConfig {}


