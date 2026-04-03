/**
 */
package fr.se301b.taskset;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Task</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.se301b.taskset.Task#getKind <em>Kind</em>}</li>
 *   <li>{@link fr.se301b.taskset.Task#getPeriod <em>Period</em>}</li>
 *   <li>{@link fr.se301b.taskset.Task#getMinimumDelay <em>Minimum Delay</em>}</li>
 *   <li>{@link fr.se301b.taskset.Task#getBehavior <em>Behavior</em>}</li>
 *   <li>{@link fr.se301b.taskset.Task#getOwnedPorts <em>Owned Ports</em>}</li>
 *   <li>{@link fr.se301b.taskset.Task#getTaskSet <em>Task Set</em>}</li>
 * </ul>
 *
 * @see fr.se301b.taskset.TasksetPackage#getTask()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='UniquePortNames PositivePeriod PositiveMinimumDelay'"
 * @generated
 */
public interface Task extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Kind</b></em>' attribute.
	 * The literals are from the enumeration {@link fr.se301b.taskset.ThreadKind}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Kind</em>' attribute.
	 * @see fr.se301b.taskset.ThreadKind
	 * @see #setKind(ThreadKind)
	 * @see fr.se301b.taskset.TasksetPackage#getTask_Kind()
	 * @model
	 * @generated
	 */
	ThreadKind getKind();

	/**
	 * Sets the value of the '{@link fr.se301b.taskset.Task#getKind <em>Kind</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Kind</em>' attribute.
	 * @see fr.se301b.taskset.ThreadKind
	 * @see #getKind()
	 * @generated
	 */
	void setKind(ThreadKind value);

	/**
	 * Returns the value of the '<em><b>Period</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Period</em>' attribute.
	 * @see #setPeriod(int)
	 * @see fr.se301b.taskset.TasksetPackage#getTask_Period()
	 * @model
	 * @generated
	 */
	int getPeriod();

	/**
	 * Sets the value of the '{@link fr.se301b.taskset.Task#getPeriod <em>Period</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Period</em>' attribute.
	 * @see #getPeriod()
	 * @generated
	 */
	void setPeriod(int value);

	/**
	 * Returns the value of the '<em><b>Minimum Delay</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Minimum Delay</em>' attribute.
	 * @see #setMinimumDelay(int)
	 * @see fr.se301b.taskset.TasksetPackage#getTask_MinimumDelay()
	 * @model
	 * @generated
	 */
	int getMinimumDelay();

	/**
	 * Sets the value of the '{@link fr.se301b.taskset.Task#getMinimumDelay <em>Minimum Delay</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Minimum Delay</em>' attribute.
	 * @see #getMinimumDelay()
	 * @generated
	 */
	void setMinimumDelay(int value);

	/**
	 * Returns the value of the '<em><b>Behavior</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Behavior</em>' attribute.
	 * @see #setBehavior(String)
	 * @see fr.se301b.taskset.TasksetPackage#getTask_Behavior()
	 * @model
	 * @generated
	 */
	String getBehavior();

	/**
	 * Sets the value of the '{@link fr.se301b.taskset.Task#getBehavior <em>Behavior</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Behavior</em>' attribute.
	 * @see #getBehavior()
	 * @generated
	 */
	void setBehavior(String value);

	/**
	 * Returns the value of the '<em><b>Owned Ports</b></em>' containment reference list.
	 * The list contents are of type {@link fr.se301b.taskset.Port}.
	 * It is bidirectional and its opposite is '{@link fr.se301b.taskset.Port#getTask <em>Task</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Owned Ports</em>' containment reference list.
	 * @see fr.se301b.taskset.TasksetPackage#getTask_OwnedPorts()
	 * @see fr.se301b.taskset.Port#getTask
	 * @model opposite="task" containment="true"
	 * @generated
	 */
	EList<Port> getOwnedPorts();

	/**
	 * Returns the value of the '<em><b>Task Set</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link fr.se301b.taskset.TaskSet#getOwnedTasks <em>Owned Tasks</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Task Set</em>' container reference.
	 * @see #setTaskSet(TaskSet)
	 * @see fr.se301b.taskset.TasksetPackage#getTask_TaskSet()
	 * @see fr.se301b.taskset.TaskSet#getOwnedTasks
	 * @model opposite="ownedTasks" transient="false"
	 * @generated
	 */
	TaskSet getTaskSet();

	/**
	 * Sets the value of the '{@link fr.se301b.taskset.Task#getTaskSet <em>Task Set</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Task Set</em>' container reference.
	 * @see #getTaskSet()
	 * @generated
	 */
	void setTaskSet(TaskSet value);

} // Task
