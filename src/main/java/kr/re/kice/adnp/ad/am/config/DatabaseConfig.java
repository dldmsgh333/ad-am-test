//package kr.re.kice.adnp.ad.am.config;
//
//import org.apache.ibatis.session.SqlSessionFactory;
//import org.mybatis.spring.SqlSessionFactoryBean;
//import org.mybatis.spring.annotation.MapperScan;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.context.properties.ConfigurationProperties;
//import org.springframework.boot.jdbc.DataSourceBuilder;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Primary;
//import org.springframework.core.env.Environment;
//import org.springframework.core.io.Resource;
//import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
//import org.springframework.jdbc.datasource.DataSourceTransactionManager;
//import org.springframework.transaction.PlatformTransactionManager;
//import org.springframework.transaction.annotation.EnableTransactionManagement;
//
//import com.zaxxer.hikari.HikariDataSource;
//
//
//@Configuration
//@EnableTransactionManagement
//@MapperScan(value = "kr.re.kice.adnp.ad.am.*", sqlSessionFactoryRef = "sqlSession")
//public class DatabaseConfig {
//
//	private static final Logger logger = LoggerFactory.getLogger(DatabaseConfig.class);
//
//    private final Environment env;
//
//    public DatabaseConfig(Environment env) {
//        this.env = env;
//    }
//
////    @Bean
////    public TenantInterceptor tenantInterceptor() {
////        return new TenantInterceptor();
////    }
////
//
//    @Bean(name = "dataSource")
//    @Primary
//    public HikariDataSource dataSource() {
////        return DataSourceBuilder.create()
////                .type(HikariDataSource.class)
////                // spring.datasource.url, username, password, driver-class-name
////                .driverClassName(env.getProperty("spring.datasource.driver-class-name"))
////                .url(env.getProperty("spring.datasource.url"))
////                .username(env.getProperty("spring.datasource.username"))
////                .password(env.getProperty("spring.datasource.password"))
////                .build();
//        String url = env.getProperty("spring.datasource.url");
//        String username = env.getProperty("spring.datasource.username");
//        String password = env.getProperty("spring.datasource.password");
//        String driverClassName = env.getProperty("spring.datasource.driver-class-name");
//
//        if (url == null || username == null || password == null || driverClassName == null) {
//            throw new IllegalStateException("Missing required spring.datasource properties: " +
//                "url=" + url + ", username=" + username + ", password=" + (password != null) +
//                ", driverClassName=" + driverClassName);
//        }
//
//        try {
//            return DataSourceBuilder.create()
//                    .type(HikariDataSource.class)
//                    .driverClassName(driverClassName)
//                    .url(url)
//                    .username(username)
//                    .password(password)
//                    .build();
//        } catch (Exception e) {
//            throw new RuntimeException("Failed to create HikariDataSource", e);
//        }
//    }
//
//  @Bean(name = "postgresqlSqlSessionFactory")
//	@Bean(name = "sqlSession")
//	public SqlSessionFactory postgresqlSqlSessionFactory(HikariDataSource dataSource) throws Exception {
//	    SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean();
//	    sqlSessionFactoryBean.setDataSource(dataSource);
//		// MyBatis Mapper Source
//		// MyBatis의 SqlSession에서 불러올 쿼리 정보
//		Resource[] res = new PathMatchingResourcePatternResolver().getResources(
//			env.getProperty("mybatis.mapper-locations"));
//		sqlSessionFactoryBean.setMapperLocations(res);
//
//		// MyBatis Config Setting
//		// MyBatis 설정 파일
//		Resource myBatisConfig = new PathMatchingResourcePatternResolver().getResource(
//			env.getProperty("mybatis.config-location"));
//		sqlSessionFactoryBean.setConfigLocation(myBatisConfig);
//
//	    // MyBatis 플러그인 등록
//		// Interceptor 추가
////		sqlSessionFactoryBean.setPlugins(new Interceptor[]{tenantInterceptor()});
//
//		return sqlSessionFactoryBean.getObject();
//	}
//
//	/*
//	@Primary
//	@Bean(name = "postgresqlSqlSessionTemplate")
//	public SqlSessionTemplate postgresqlSqlSessionTemplate(SqlSessionFactory sqlSessionFactory) {
//	    return new SqlSessionTemplate(sqlSessionFactory);
//	}
//	*/
//
//	@Primary
//	@Bean(name = "transactionManager")
//	public PlatformTransactionManager transactionManager(HikariDataSource dataSource) {
//		return new DataSourceTransactionManager(dataSource);
//	}
//}
