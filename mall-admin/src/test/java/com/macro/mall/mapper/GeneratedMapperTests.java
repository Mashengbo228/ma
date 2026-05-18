package com.macro.mall.mapper;

import com.macro.mall.MallAdminApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.type.filter.TypeFilter;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = MallAdminApplication.class)
@Transactional
@Rollback
public class GeneratedMapperTests {
    @Autowired
    private ApplicationContext applicationContext;

    @Test
    public void shouldCountAndSelectByExampleForAllMappers() throws Exception {
        for (Class<?> mapperClass : getMapperClasses()) {
            Object mapper = applicationContext.getBean(mapperClass);
            Class<?> exampleClass = getExampleClass(mapperClass);
            Object example = newExample(exampleClass);
            long count = ((Number) invoke(mapperClass, mapper, "countByExample", new Class[]{exampleClass}, example)).longValue();
            List<?> records = castList(invoke(mapperClass, mapper, "selectByExample", new Class[]{exampleClass}, example));
            assertNotNull(records, mapperClass.getSimpleName() + " selectByExample 返回结果为空");
            assertEquals(count, records.size(), mapperClass.getSimpleName() + " countByExample 与 selectByExample 数量不一致");
            assertFalse(records.isEmpty(), mapperClass.getSimpleName() + " 缺少可用于真实业务场景验证的基础数据");
        }
    }

    @Test
    public void shouldSelectAndUpdateExistingRecordsForAllMappers() throws Exception {
        for (Class<?> mapperClass : getMapperClasses()) {
            Object mapper = applicationContext.getBean(mapperClass);
            Class<?> exampleClass = getExampleClass(mapperClass);
            Class<?> recordClass = getRecordClass(mapperClass);
            List<?> records = castList(invoke(mapperClass, mapper, "selectByExample", new Class[]{exampleClass}, newExample(exampleClass)));
            assertFalse(records.isEmpty(), mapperClass.getSimpleName() + " 缺少可用于更新场景验证的基础数据");
            Object existingRecord = records.get(0);
            Long id = getId(existingRecord);
            Object selectedRecord = invoke(mapperClass, mapper, "selectByPrimaryKey", new Class[]{Long.class}, id);
            assertNotNull(selectedRecord, mapperClass.getSimpleName() + " selectByPrimaryKey 未查询到已有记录");

            Object updateByPrimaryKeySelectiveRecord = cloneRecord(existingRecord, recordClass);
            int updateByPrimaryKeySelectiveCount = ((Number) invoke(mapperClass, mapper, "updateByPrimaryKeySelective", new Class[]{recordClass}, updateByPrimaryKeySelectiveRecord)).intValue();
            assertEquals(1, updateByPrimaryKeySelectiveCount, mapperClass.getSimpleName() + " updateByPrimaryKeySelective 未命中已有记录");

            Object updateByPrimaryKeyRecord = cloneRecord(existingRecord, recordClass);
            int updateByPrimaryKeyCount = ((Number) invoke(mapperClass, mapper, "updateByPrimaryKey", new Class[]{recordClass}, updateByPrimaryKeyRecord)).intValue();
            assertEquals(1, updateByPrimaryKeyCount, mapperClass.getSimpleName() + " updateByPrimaryKey 未命中已有记录");

            Object example = newExampleById(exampleClass, id);
            Object updateByExampleSelectiveRecord = cloneRecord(existingRecord, recordClass);
            int updateByExampleSelectiveCount = ((Number) invoke(mapperClass, mapper, "updateByExampleSelective", new Class[]{recordClass, exampleClass}, updateByExampleSelectiveRecord, example)).intValue();
            assertEquals(1, updateByExampleSelectiveCount, mapperClass.getSimpleName() + " updateByExampleSelective 未命中已有记录");

            Object updateByExampleRecord = cloneRecord(existingRecord, recordClass);
            int updateByExampleCount = ((Number) invoke(mapperClass, mapper, "updateByExample", new Class[]{recordClass, exampleClass}, updateByExampleRecord, newExampleById(exampleClass, id))).intValue();
            assertEquals(1, updateByExampleCount, mapperClass.getSimpleName() + " updateByExample 未命中已有记录");
        }
    }

    @Test
    public void shouldInsertAndDeleteForAllMappers() throws Exception {
        for (Class<?> mapperClass : getMapperClasses()) {
            Object mapper = applicationContext.getBean(mapperClass);
            Class<?> exampleClass = getExampleClass(mapperClass);
            Class<?> recordClass = getRecordClass(mapperClass);
            List<?> records = castList(invoke(mapperClass, mapper, "selectByExample", new Class[]{exampleClass}, newExample(exampleClass)));
            assertFalse(records.isEmpty(), mapperClass.getSimpleName() + " 缺少可用于新增删除场景验证的基础数据");
            Object existingRecord = records.get(0);

            Object insertRecord = cloneRecord(existingRecord, recordClass);
            prepareRecordForInsert(insertRecord, mapperClass.getSimpleName() + "Insert");
            int insertCount = ((Number) invoke(mapperClass, mapper, "insert", new Class[]{recordClass}, insertRecord)).intValue();
            assertEquals(1, insertCount, mapperClass.getSimpleName() + " insert 执行失败");
            Long insertedId = getId(insertRecord);
            assertNotNull(insertedId, mapperClass.getSimpleName() + " insert 后未回填主键");
            Object insertedRecord = invoke(mapperClass, mapper, "selectByPrimaryKey", new Class[]{Long.class}, insertedId);
            assertNotNull(insertedRecord, mapperClass.getSimpleName() + " insert 后无法查询到新增记录");
            int deleteByPrimaryKeyCount = ((Number) invoke(mapperClass, mapper, "deleteByPrimaryKey", new Class[]{Long.class}, insertedId)).intValue();
            assertEquals(1, deleteByPrimaryKeyCount, mapperClass.getSimpleName() + " deleteByPrimaryKey 未删除新增记录");
            assertNull(invoke(mapperClass, mapper, "selectByPrimaryKey", new Class[]{Long.class}, insertedId), mapperClass.getSimpleName() + " deleteByPrimaryKey 后仍能查询到记录");

            Object insertSelectiveRecord = cloneRecord(existingRecord, recordClass);
            prepareRecordForInsert(insertSelectiveRecord, mapperClass.getSimpleName() + "Selective");
            int insertSelectiveCount = ((Number) invoke(mapperClass, mapper, "insertSelective", new Class[]{recordClass}, insertSelectiveRecord)).intValue();
            assertEquals(1, insertSelectiveCount, mapperClass.getSimpleName() + " insertSelective 执行失败");
            Long selectiveInsertedId = getId(insertSelectiveRecord);
            assertNotNull(selectiveInsertedId, mapperClass.getSimpleName() + " insertSelective 后未回填主键");
            int deleteByExampleCount = ((Number) invoke(mapperClass, mapper, "deleteByExample", new Class[]{exampleClass}, newExampleById(exampleClass, selectiveInsertedId))).intValue();
            assertEquals(1, deleteByExampleCount, mapperClass.getSimpleName() + " deleteByExample 未删除新增记录");
            assertNull(invoke(mapperClass, mapper, "selectByPrimaryKey", new Class[]{Long.class}, selectiveInsertedId), mapperClass.getSimpleName() + " deleteByExample 后仍能查询到记录");
        }
    }

    private List<Class<?>> getMapperClasses() throws ClassNotFoundException {
        ClassPathScanningCandidateComponentProvider scanner = new ClassPathScanningCandidateComponentProvider(false) {
            @Override
            protected boolean isCandidateComponent(org.springframework.beans.factory.annotation.AnnotatedBeanDefinition beanDefinition) {
                return beanDefinition.getMetadata().isIndependent();
            }
        };
        TypeFilter includeAll = (metadataReader, metadataReaderFactory) -> true;
        scanner.addIncludeFilter(includeAll);
        Set<BeanDefinition> beanDefinitions = scanner.findCandidateComponents("com.macro.mall.mapper");
        List<Class<?>> mapperClasses = new ArrayList<>();
        for (BeanDefinition beanDefinition : beanDefinitions) {
            Class<?> mapperClass = Class.forName(beanDefinition.getBeanClassName());
            if (mapperClass.isInterface() && mapperClass.getSimpleName().endsWith("Mapper")) {
                mapperClasses.add(mapperClass);
            }
        }
        mapperClasses.sort(Comparator.comparing(Class::getSimpleName));
        assertFalse(mapperClasses.isEmpty(), "未扫描到任何 Mapper 接口");
        return mapperClasses;
    }

    private Class<?> getExampleClass(Class<?> mapperClass) {
        return getMethod(mapperClass, "countByExample", 1).getParameterTypes()[0];
    }

    private Class<?> getRecordClass(Class<?> mapperClass) {
        return getMethod(mapperClass, "insert", 1).getParameterTypes()[0];
    }

    private Method getMethod(Class<?> mapperClass, String methodName, int parameterCount) {
        for (Method method : mapperClass.getMethods()) {
            if (method.getName().equals(methodName) && method.getParameterCount() == parameterCount) {
                return method;
            }
        }
        throw new IllegalStateException(mapperClass.getSimpleName() + " 缺少方法: " + methodName);
    }

    private Object newExample(Class<?> exampleClass) throws Exception {
        Object example = exampleClass.getDeclaredConstructor().newInstance();
        Method setOrderByClause = exampleClass.getMethod("setOrderByClause", String.class);
        setOrderByClause.invoke(example, "id asc");
        return example;
    }

    private Object newExampleById(Class<?> exampleClass, Long id) throws Exception {
        Object example = newExample(exampleClass);
        Object criteria = exampleClass.getMethod("createCriteria").invoke(example);
        criteria.getClass().getMethod("andIdEqualTo", Long.class).invoke(criteria, id);
        return example;
    }

    private Object cloneRecord(Object source, Class<?> recordClass) throws Exception {
        Object target = recordClass.getDeclaredConstructor().newInstance();
        BeanUtils.copyProperties(source, target);
        return target;
    }

    private void prepareRecordForInsert(Object record, String seed) throws Exception {
        PropertyDescriptor[] propertyDescriptors = BeanUtils.getPropertyDescriptors(record.getClass());
        for (PropertyDescriptor propertyDescriptor : propertyDescriptors) {
            Method readMethod = propertyDescriptor.getReadMethod();
            Method writeMethod = propertyDescriptor.getWriteMethod();
            if (readMethod == null || writeMethod == null || "class".equals(propertyDescriptor.getName())) {
                continue;
            }
            Object value = readMethod.invoke(record);
            if ("id".equals(propertyDescriptor.getName())) {
                writeMethod.invoke(record, new Object[]{null});
                continue;
            }
            if (value == null) {
                continue;
            }
            Class<?> propertyType = propertyDescriptor.getPropertyType();
            if (String.class.equals(propertyType)) {
                writeMethod.invoke(record, mutateString((String) value, seed));
                continue;
            }
            if (Date.class.equals(propertyType)) {
                writeMethod.invoke(record, new Date(((Date) value).getTime() + Math.abs(seed.hashCode() % 1000)));
            }
        }
    }

    private String mutateString(String value, String seed) {
        String normalizedSeed = seed.replaceAll("[^A-Za-z0-9]", "");
        String replacement = normalizedSeed.isEmpty() ? "T1" : normalizedSeed;
        if (value.isEmpty()) {
            return replacement.substring(0, 1);
        }
        if (value.length() == 1) {
            return replacement.substring(0, 1);
        }
        int replaceLength = Math.min(Math.min(4, replacement.length()), value.length());
        return value.substring(0, value.length() - replaceLength) + replacement.substring(0, replaceLength);
    }

    private Long getId(Object record) throws Exception {
        Object id = record.getClass().getMethod("getId").invoke(record);
        assertTrue(id == null || id instanceof Long, record.getClass().getSimpleName() + " 的主键类型不是 Long");
        return (Long) id;
    }

    @SuppressWarnings("unchecked")
    private List<?> castList(Object value) {
        return (List<?>) value;
    }

    private Object invoke(Class<?> mapperClass, Object mapper, String methodName, Class<?>[] parameterTypes, Object... args) throws Exception {
        Method method = mapperClass.getMethod(methodName, parameterTypes);
        return method.invoke(mapper, args);
    }
}
