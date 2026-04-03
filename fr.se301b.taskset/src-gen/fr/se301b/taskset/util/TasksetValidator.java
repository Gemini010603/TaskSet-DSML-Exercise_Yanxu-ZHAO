/**
 */
package fr.se301b.taskset.util;

import fr.se301b.taskset.*;

import java.util.Map;

import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see fr.se301b.taskset.TasksetPackage
 * @generated
 */
public class TasksetValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final TasksetValidator INSTANCE = new TasksetValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "fr.se301b.taskset";

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 0;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TasksetValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
		return TasksetPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		switch (classifierID) {
		case TasksetPackage.TASK_SET:
			return validateTaskSet((TaskSet) value, diagnostics, context);
		case TasksetPackage.TASK:
			return validateTask((Task) value, diagnostics, context);
		case TasksetPackage.PORT:
			return validatePort((Port) value, diagnostics, context);
		case TasksetPackage.CONNECTION:
			return validateConnection((Connection) value, diagnostics, context);
		case TasksetPackage.NAMED_ELEMENT:
			return validateNamedElement((NamedElement) value, diagnostics, context);
		case TasksetPackage.DATA_TYPE:
			return validateDataType((DataType) value, diagnostics, context);
		case TasksetPackage.THREAD_KIND:
			return validateThreadKind((ThreadKind) value, diagnostics, context);
		case TasksetPackage.SCHEDULING_POLICY:
			return validateSchedulingPolicy((SchedulingPolicy) value, diagnostics, context);
		case TasksetPackage.PORT_DIRECTION:
			return validatePortDirection((PortDirection) value, diagnostics, context);
		default:
			return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTaskSet(TaskSet taskSet, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(taskSet, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(taskSet, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(taskSet, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(taskSet, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(taskSet, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(taskSet, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(taskSet, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(taskSet, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(taskSet, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateTaskSet_UniqueTaskNames(taskSet, diagnostics, context);
		return result;
	}

	/**
	 * Validates the UniqueTaskNames constraint of '<em>Task Set</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateTaskSet_UniqueTaskNames(TaskSet taskSet, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		java.util.List<String> names = new java.util.ArrayList<>();
	    for (Task task : taskSet.getOwnedTasks()) {
	        String name = task.getName();
	        if (name != null && names.contains(name)) {
	            if (diagnostics != null) {
	                diagnostics.add(createDiagnostic(
	                    Diagnostic.ERROR,
	                    DIAGNOSTIC_SOURCE,
	                    0,
	                    "_UI_GenericConstraint_diagnostic",
	                    new Object[] { "UniqueTaskNames", "Task names must be unique. Duplicate: " + name },
	                    new Object[] { taskSet, task },
	                    context));
	            }
	            return false;
	        }
	        names.add(name);
	    }
	    return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTask(Task task, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(task, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(task, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(task, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(task, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(task, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(task, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(task, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(task, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(task, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateTask_UniquePortNames(task, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateTask_PositivePeriod(task, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateTask_PositiveMinimumDelay(task, diagnostics, context);
		return result;
	}

	/**
	 * Validates the UniquePortNames constraint of '<em>Task</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateTask_UniquePortNames(Task task, DiagnosticChain diagnostics, Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		java.util.List<String> names = new java.util.ArrayList<>();
	    for (Port port : task.getOwnedPorts()) {
	        String name = port.getName();
	        if (name != null && names.contains(name)) {
	            if (diagnostics != null) {
	                diagnostics.add(createDiagnostic(
	                    Diagnostic.ERROR,
	                    DIAGNOSTIC_SOURCE,
	                    0,
	                    "_UI_GenericConstraint_diagnostic",
	                    new Object[] { "UniquePortNames", "Port names must be unique within task. Duplicate: " + name },
	                    new Object[] { task, port },
	                    context));
	            }
	            return false;
	        }
	        names.add(name);
	    }
	    return true;
	}

	/**
	 * Validates the PositivePeriod constraint of '<em>Task</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateTask_PositivePeriod(Task task, DiagnosticChain diagnostics, Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (task.getKind() == ThreadKind.PERIODIC && task.getPeriod() <= 0) {
	        if (diagnostics != null) {
	            diagnostics.add(createDiagnostic(
	                Diagnostic.ERROR,
	                DIAGNOSTIC_SOURCE,
	                0,
	                "_UI_GenericConstraint_diagnostic",
	                new Object[] { "PositivePeriod", "Periodic task must have positive period" },
	                new Object[] { task },
	                context));
	        }
	        return false;
	    }
	    return true;
	}

	/**
	 * Validates the PositiveMinimumDelay constraint of '<em>Task</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateTask_PositiveMinimumDelay(Task task, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (task.getKind() == ThreadKind.SPORADIC && task.getMinimumDelay() <= 0) {
	        if (diagnostics != null) {
	            diagnostics.add(createDiagnostic(
	                Diagnostic.ERROR,
	                DIAGNOSTIC_SOURCE,
	                0,
	                "_UI_GenericConstraint_diagnostic",
	                new Object[] { "PositiveMinimumDelay", "Sporadic task must have positive minimum delay" },
	                new Object[] { task },
	                context));
	        }
	        return false;
	    }
	    return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePort(Port port, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(port, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateConnection(Connection connection, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(connection, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(connection, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(connection, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(connection, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(connection, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(connection, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(connection, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(connection, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(connection, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateConnection_PortTypesMatch(connection, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateConnection_SourceIsOutput(connection, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateConnection_DestIsInput(connection, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateConnection_PositiveQueueSize(connection, diagnostics, context);
		return result;
	}

	/**
	 * Validates the PortTypesMatch constraint of '<em>Connection</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateConnection_PortTypesMatch(Connection connection, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		Port source = connection.getSourcePort();
	    Port dest = connection.getDestPort();
	    if (source != null && dest != null && source.getDataType() != dest.getDataType()) {
	        if (diagnostics != null) {
	            diagnostics.add(createDiagnostic(
	                Diagnostic.ERROR,
	                DIAGNOSTIC_SOURCE,
	                0,
	                "_UI_GenericConstraint_diagnostic",
	                new Object[] { "PortTypesMatch", "Source and destination ports must have the same data type" },
	                new Object[] { connection },
	                context));
	        }
	        return false;
	    }
	    return true;
	}

	/**
	 * Validates the SourceIsOutput constraint of '<em>Connection</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateConnection_SourceIsOutput(Connection connection, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		Port source = connection.getSourcePort();
	    if (source != null && source.getDirection() != PortDirection.OUT) {
	        if (diagnostics != null) {
	            diagnostics.add(createDiagnostic(
	                Diagnostic.ERROR,
	                DIAGNOSTIC_SOURCE,
	                0,
	                "_UI_GenericConstraint_diagnostic",
	                new Object[] { "SourceIsOutput", "Source port must be an output port" },
	                new Object[] { connection },
	                context));
	        }
	        return false;
	    }
	    return true;
	}

	/**
	 * Validates the DestIsInput constraint of '<em>Connection</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateConnection_DestIsInput(Connection connection, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		Port dest = connection.getDestPort();
	    if (dest != null && dest.getDirection() != PortDirection.IN) {
	        if (diagnostics != null) {
	            diagnostics.add(createDiagnostic(
	                Diagnostic.ERROR,
	                DIAGNOSTIC_SOURCE,
	                0,
	                "_UI_GenericConstraint_diagnostic",
	                new Object[] { "DestIsInput", "Destination port must be an input port" },
	                new Object[] { connection },
	                context));
	        }
	        return false;
	    }
	    return true;
	}

	/**
	 * Validates the PositiveQueueSize constraint of '<em>Connection</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated NOT
	 */
	public boolean validateConnection_PositiveQueueSize(Connection connection, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		// TODO implement the constraint
		// -> specify the condition that violates the constraint
		// -> verify the diagnostic details, including severity, code, and message
		// Ensure that you remove @generated or mark it @generated NOT
		if (connection.getQueueSize() <= 0) {
	        if (diagnostics != null) {
	            diagnostics.add(createDiagnostic(
	                Diagnostic.ERROR,
	                DIAGNOSTIC_SOURCE,
	                0,
	                "_UI_GenericConstraint_diagnostic",
	                new Object[] { "PositiveQueueSize", "Queue size must be positive" },
	                new Object[] { connection },
	                context));
	        }
	        return false;
	    }
	    return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateNamedElement(NamedElement namedElement, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(namedElement, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateDataType(DataType dataType, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateThreadKind(ThreadKind threadKind, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateSchedulingPolicy(SchedulingPolicy schedulingPolicy, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePortDirection(PortDirection portDirection, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return true;
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //TasksetValidator
